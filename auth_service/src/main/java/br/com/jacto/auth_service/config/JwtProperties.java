package br.com.jacto.auth_service.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.security.jwt")
public record JwtProperties(
        String keystoreLocation,
        String keystorePassword,
        String keyAlias,
        String privateKeyPassphrase
) {}