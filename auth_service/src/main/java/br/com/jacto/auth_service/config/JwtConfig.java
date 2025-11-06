package br.com.jacto.auth_service.config;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.core.io.ClassPathResource;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import java.security.KeyStore;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.UUID;
import org.springframework.context.annotation.Bean;

@Configuration
@EnableConfigurationProperties(JwtProperties.class)
public class JwtConfig {

    @Bean
    public KeyStore keyStore(JwtProperties jwtProperties) {
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            // Use properties from JwtProperties
            ClassPathResource resource = new ClassPathResource(jwtProperties.keystoreLocation());
            keyStore.load(resource.getInputStream(), jwtProperties.keystorePassword().toCharArray());
            return keyStore;
        } catch (Exception e) {
            throw new IllegalStateException("Unable to load keystore: " + jwtProperties.keystoreLocation(), e);
        }
    }

    @Bean
    public JWKSource<SecurityContext> jwkSource(JWKSet jwkSet) {
        return new ImmutableJWKSet<>(jwkSet);
    }

    @Bean
    public JwtEncoder jwtEncoder(JWKSource<SecurityContext> jwkSource) {
        return new NimbusJwtEncoder(jwkSource);
    }

    @Bean
    public JwtDecoder jwtDecoder(JWKSet jwkSet) throws JOSEException {
        return NimbusJwtDecoder.withPublicKey((RSAPublicKey) jwkSet.getKeys().get(0).toRSAKey().toPublicKey()).build();
    }

    @Bean
    public JWKSet jwkSet(KeyStore keyStore, JwtProperties jwtProperties) {
        try {
            RSAPrivateKey privateKey = (RSAPrivateKey) keyStore.getKey(jwtProperties.keyAlias(), jwtProperties.privateKeyPassphrase().toCharArray());
            RSAPublicKey publicKey = (RSAPublicKey) keyStore.getCertificate(jwtProperties.keyAlias()).getPublicKey();
            RSAKey rsaKey = new RSAKey.Builder(publicKey)
                    .privateKey(privateKey)
                    .keyID(UUID.randomUUID().toString())
                    .build();
            return new JWKSet(rsaKey);
        } catch (Exception e) {
            throw new IllegalStateException("Unable to load keys from keystore", e);
        }
    }
}
