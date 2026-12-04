
package tn.esprit.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;

@SpringBootApplication
@EnableDiscoveryClient
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }

    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {

        return builder.routes()

                // =============== EXCHANGE ===============

                .route("exchange-api", r -> r.path("/api/exchanges/**")
                        .uri("lb://exchange"))

                .route("exchange-docs", r -> r.path("/exchange/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri("lb://exchange"))


                // =============== USER AUTH ===============

                .route("user-auth", r -> r.path("/api/auth/**")
                        .uri("lb://user-service"))


                // =============== USER MANAGEMENT ===============

                .route("user-api", r -> r.path(
                                "/api/users",
                                "/api/users/**")
                        .uri("lb://user-service"))


                // =============== USER PROFILES ===============

                .route("user-profiles", r -> r.path(
                                "/api/profiles",
                                "/api/profiles/**")
                        .uri("lb://user-service"))


                // =============== USER SWAGGER ===============

                .route("user-docs", r -> r.path("/user/v3/api-docs")
                        .filters(f -> f.rewritePath(
                                "/user/v3/api-docs",
                                "/v3/api-docs"))
                        .uri("lb://user-service"))

                .build();
    }
}
