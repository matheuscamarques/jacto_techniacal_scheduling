package br.com.jacto.geocoding_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class GeocodingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GeocodingServiceApplication.class, args);
    }

}
