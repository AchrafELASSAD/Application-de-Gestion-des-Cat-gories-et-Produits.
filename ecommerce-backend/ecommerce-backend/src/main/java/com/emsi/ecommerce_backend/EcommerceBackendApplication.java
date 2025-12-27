package com.emsi.ecommerce_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {
        "com.emsi.ecommerce_backend",
        "com.emsi.ecommerce",
        "controllers",
        "services",
        "repositories",
        "config"
})
@EntityScan(basePackages = {
        "com.emsi.ecommerce.entities",
        "entities"
})
@EnableJpaRepositories(basePackages = {
        "com.emsi.ecommerce.repositories",
        "repositories"
})
public class EcommerceBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcommerceBackendApplication.class, args);
    }
}