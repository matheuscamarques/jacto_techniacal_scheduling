# Serviço de Autenticação (`auth-service`)

Este documento detalha a especificação do `auth-service`, responsável pelo gerenciamento de autenticação e autorização no sistema de agendamento Jacto.

## Visão Geral

O `auth-service` é um componente central da arquitetura de segurança, garantindo que apenas usuários autenticados e autorizados possam acessar os recursos protegidos do sistema. Ele implementa um fluxo de autenticação baseado em JWT (JSON Web Tokens).

## Tecnologias

-   **Framework:** Spring Boot
-   **Segurança:** Spring Security
-   **Tokens:** JSON Web Tokens (JWT)
-   **Banco de Dados:** PostgreSQL (para armazenar informações de usuários e permissões)

## Responsabilidades

-   **Autenticação de Usuários:**
    -   Validar as credenciais (login e senha) dos usuários.
    -   Gerar um JWT em caso de sucesso na autenticação.
-   **Autorização de Acessos:**
    -   Gerenciar as permissões e papéis (roles) dos usuários.
    -   Proteger os endpoints da aplicação, garantindo que o usuário tenha a permissão necessária para acessá-los.
-   **Gerenciamento de Identidade:**
    -   Permitir o registro de novas identidades de usuário (login, senha).
    -   Associar papéis (roles) a uma identidade para fins de autorização.
    -   Publicar um evento (ex: `user.created`) via Apache Kafka sempre que uma nova identidade de usuário for criada, para que outros serviços (como o `user-service`) possam reagir.
-   **Validação de Tokens:**
    -   Prover um mecanismo para que outros microserviços possam validar a autenticidade e a expiração de um JWT.

## Fluxo de Autenticação

1.  O usuário envia suas credenciais (login/senha) para o endpoint de login do `auth-service`.
2.  O `auth-service` valida as credenciais contra os dados armazenados no banco de dados.
3.  Se as credenciais forem válidas, o serviço gera um JWT contendo as informações do usuário e suas permissões.
4.  O JWT é retornado ao cliente.
5.  Para acessar recursos protegidos em outros microserviços, o cliente deve incluir o JWT no cabeçalho `Authorization` de cada requisição (Ex: `Authorization: Bearer <token>`).
6.  O **API Gateway** ou cada microserviço individualmente pode validar o token junto ao `auth-service` (ou usando uma chave pública) antes de permitir o acesso ao recurso.

## Endpoints da API (Exemplos)

-   `POST /auth/login`: Autentica um usuário e retorna um JWT.
-   `POST /auth/register`: Registra uma nova identidade de usuário (cria o usuário com credenciais e papéis básicos).
-   `GET /auth/validate`: Valida um token JWT e retorna as informações de identidade (ID, username, roles).

> **Nota:** O gerenciamento completo do perfil do usuário (nome, contato, etc.) é de responsabilidade do `user-service`. O `auth-service` apenas gerencia as informações necessárias para autenticação e autorização.
