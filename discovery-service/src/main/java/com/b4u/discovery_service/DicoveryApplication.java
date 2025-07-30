package com.b4u.discovery_service;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class DicoveryApplication {
    public static void main(String[] args) {
        new SpringApplicationBuilder(DicoveryApplication.class).run(args);
    }
}
