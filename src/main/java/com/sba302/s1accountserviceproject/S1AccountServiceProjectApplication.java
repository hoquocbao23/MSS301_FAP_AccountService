package com.sba302.s1accountserviceproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan({"com.sba302.s1accountserviceproject.config", "com.sba302.s1accountserviceproject.service", "com.sba302.s1accountserviceproject.controller", "com.sba302.s1accountserviceproject.mapper"})
@EnableJpaRepositories(basePackages = "com.sba302.s1accountserviceproject.repository")
@EntityScan(basePackages = "com.sba302.s1accountserviceproject.entity")
public class S1AccountServiceProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(S1AccountServiceProjectApplication.class, args);
    }

}
