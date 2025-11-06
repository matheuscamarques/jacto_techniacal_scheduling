package br.com.jacto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtDecoders;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;

import br.com.jacto.common.interceptor.TraceIdRequestInterceptor;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
@EnableDiscoveryClient
public class SchedulingServiceApplication implements WebMvcConfigurer {

    public static void main(String[] args) {
        SpringApplication.run(SchedulingServiceApplication.class, args);
    }

    @Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(new TraceIdRequestInterceptor());
	}

	@Bean
	public JwtDecoder jwtDecoder() {
		return JwtDecoders.fromIssuerLocation("http://localhost:8080/auth");
	}

}
