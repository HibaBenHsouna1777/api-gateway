
package com.university.soa.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    /**
     * Configuration programmatique des routes
     * Alternative au fichier application.yml
     */
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
            // Route Billing SOAP
            .route("billing-soap", r -> r
                .path("/billing/soap/**")
                .filters(f -> f
                    .rewritePath("/billing/soap/(?<segment>.*)", "/${segment}")
                    .addResponseHeader("X-Service", "BillingService-SOAP")
                )
                .uri("http://localhost:5046")
            )
            
            // Route Billing REST
            .route("billing-rest", r -> r
                .path("/billing/api/**")
                .filters(f -> f
                    .rewritePath("/billing/api/(?<segment>.*)", "/api/${segment}")
                    .addResponseHeader("X-Service", "BillingService-REST")
                )
                .uri("http://localhost:5046")
            )
            
            // Route Grade Service
            .route("grade-service", r -> r
                .path("/grades/**")
                .filters(f -> f
                    .rewritePath("/grades/(?<segment>.*)", "/api/${segment}")
                    .addResponseHeader("X-Service", "GradeService")
                )
                .uri("http://localhost:8000")
            )
            
            .build();
    }
}
