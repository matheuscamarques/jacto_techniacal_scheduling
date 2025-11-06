# Configuração de Segurança para Novos Serviços

Este documento descreve o processo para configurar a segurança em um novo microserviço dentro do ecossistema Jacto, garantindo que ele se integre corretamente com o `auth-service` para autenticação e autorização baseadas em JWT.

## Visão Geral

A arquitetura de segurança é centralizada e projetada para ser escalável:

-   **Servidor de Configuração (`config-server`):** Centraliza todas as configurações dos microserviços, incluindo as de segurança.
-   **API Gateway (`api-gateway`):** Ponto de entrada único para todas as requisições externas. Roteia o tráfego para os serviços internos e expõe o `auth-service` publicamente.
-   **Servidor de Autorização (`auth-service`):** Responsável por autenticar usuários e emitir JSON Web Tokens (JWT). Opera por trás do API Gateway.
-   **Servidor de Recursos (outros microserviços):** Protege seus endpoints, validando os JWTs recebidos a cada requisição.

Qualquer novo serviço (ex: `scheduling-service`, `report-service`) deve ser configurado como um **Servidor de Recursos**.

## Passo a Passo para Configuração

### 1. Adicionar Dependências de Segurança

Adicione as seguintes dependências ao `pom.xml` do seu serviço para habilitar o Spring Security e a validação de tokens JWT:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-oauth2-resource-server</artifactId>
</dependency>
```

### 2. Configurar o Servidor de Recursos

Crie uma classe `SecurityConfig` para configurar o Spring Security. Esta classe deve:
-   Habilitar a segurança web (`@EnableWebSecurity`).
-   Habilitar a segurança em nível de método (`@EnableMethodSecurity`) para permitir o uso de anotações como `@PreAuthorize`.
-   Configurar o serviço como um servidor de recursos OAuth2 que utiliza JWTs.
-   Integrar um conversor customizado (`JwtAuthConverter`) para extrair as permissões (roles/scopes) do token.

**Exemplo (`SecurityConfig.java`):**

```java
package br.com.jacto.your_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthConverter jwtAuthConverter;

    public SecurityConfig(JwtAuthConverter jwtAuthConverter) {
        this.jwtAuthConverter = jwtAuthConverter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        // Permite acesso público a endpoints de documentação e health check
                        .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html", "/actuator/**").permitAll()
                        // Exige autenticação para qualquer outra requisição
                        .anyRequest().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt
                                // Define o conversor customizado para o token JWT
                                .jwtAuthenticationConverter(jwtAuthConverter)
                        )
                );
        return http.build();
    }
}
```

### 3. Implementar o Conversor de JWT (`JwtAuthConverter`)

Este componente é crucial para traduzir as informações do JWT (especialmente os `scopes`) em permissões que o Spring Security entende (`GrantedAuthority`). O `auth-service` emite os papéis do usuário no campo `scope` do JWT.

**Exemplo (`JwtAuthConverter.java`):**

```java
package br.com.jacto.your_service.config;

import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Collections;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class JwtAuthConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    private final JwtGrantedAuthoritiesConverter jwtGrantedAuthoritiesConverter = new JwtGrantedAuthoritiesConverter();

    @Override
    public AbstractAuthenticationToken convert(@NonNull Jwt jwt) {
        // Concatena as authorities padrão com as extraídas do campo "scope"
        Collection<GrantedAuthority> authorities = Stream.concat(
                jwtGrantedAuthoritiesConverter.convert(jwt).stream(),
                extractResourceRoles(jwt).stream()
        ).collect(Collectors.toSet());

        return new JwtAuthenticationToken(jwt, authorities, jwt.getClaim("sub"));
    }

    private Collection<? extends GrantedAuthority> extractResourceRoles(Jwt jwt) {
        Collection<String> scopes = jwt.getClaimAsStringList("scope");
        if (scopes == null) {
            return Collections.emptySet();
        }

        // Mapeia cada scope para uma SimpleGrantedAuthority
        return scopes.stream()
                .map(role -> new SimpleGrantedAuthority(role.toUpperCase()))
                .collect(Collectors.toSet());
    }
}
```

### 4. Configurar as Propriedades da Aplicação

Todas as configurações devem ser centralizadas no repositório `config-repo`. Crie ou modifique o arquivo de propriedades do seu serviço (ex: `config-repo/your-service.properties`) e adicione a URI do emissor do token.

Esta URI **deve** apontar para o `auth-service` através do `api-gateway`.

```properties
# config-repo/your-service.properties

# Configurações de Segurança
spring.security.oauth2.resourceserver.jwt.issuer-uri=http://localhost:8080/auth
```
> **Por que usar o endereço do Gateway?** O `api-gateway` (rodando em `localhost:8080`) atua como a fachada de segurança. Os serviços de recursos (resource servers) precisam validar os tokens JWT que recebem. Para isso, eles contatam o `issuer-uri` para obter a chave pública do emissor (o `auth-service`). Ao apontar para o gateway, garantimos um ponto de acesso único e desacoplamos os serviços da localização exata do `auth-service`. O gateway então roteia a requisição para o `auth-service` obter os metadados de configuração OpenID e as chaves JWKS.

### 5. Proteger Endpoints com Autorização

Com a configuração acima, todos os endpoints (exceto os liberados em `SecurityConfig`) já exigem um JWT válido. Para adicionar uma camada de autorização baseada em papéis (roles), use a anotação `@PreAuthorize` em seus métodos de Controller.

**Exemplo:**

```java
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class YourController {

    @GetMapping("/admin/data")
    @PreAuthorize("hasAuthority('ADMIN')") // Apenas usuários com o papel 'ADMIN' podem acessar
    public String getAdminData() {
        return "This is admin data.";
    }

    @GetMapping("/user/data")
    @PreAuthorize("hasAuthority('USER')") // Apenas usuários com o papel 'USER' podem acessar
    public String getUserData() {
        return "This is user data.";
    }
}
```
> **Nota:** Graças à configuração `GrantedAuthorityDefaults` no `auth-service`, os papéis não possuem o prefixo `ROLE_`. Use diretamente o nome do papel, como `'ADMIN'` ou `'TECHNICIAN'`.
