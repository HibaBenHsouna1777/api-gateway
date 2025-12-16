package com.university.soa.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
@RestController
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
        System.out.println("🚀 API Gateway started successfully!");
        System.out.println("📍 Gateway URL: http://localhost:8081");
        System.out.println("📍 Actuator: http://localhost:8081/actuator");
    }

    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("service", "University SOA API Gateway");
        response.put("version", "1.0.0");
        response.put("description", "Gateway pour router les requêtes vers les microservices");
        response.put("timestamp", LocalDateTime.now());
        
        Map<String, Object> routes = new HashMap<>();
        routes.put("billing_rest", "/billing/api/**");
        routes.put("billing_soap", "/billing/soap/**");
        routes.put("grades", "/grades/**");
        response.put("routes", routes);
        
        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("health", "/actuator/health");
        endpoints.put("info", "/actuator/info");
        endpoints.put("routes", "/actuator/gateway/routes");
        response.put("endpoints", endpoints);
        
        return response;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("gateway", "healthy");
        response.put("timestamp", LocalDateTime.now());
        return response;
    }
}

