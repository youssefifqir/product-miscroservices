package com.youssef.gateway.filter;

import com.youssef.gateway.client.AuthorizationClient;
import com.youssef.gateway.dto.AuthResponseDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Slf4j
@Component
public class AuthorizationFilterFactory extends AbstractGatewayFilterFactory<Object> {

    private final AuthorizationClient authorizationClient;

    public AuthorizationFilterFactory(@Lazy AuthorizationClient authorizationClient) {
        super(Object.class);
        this.authorizationClient = authorizationClient;
    }

    @Override
    public GatewayFilter apply(Object config) {
        return (exchange, chain) -> {
            try {
                // Extract headers
                String username = exchange.getRequest().getHeaders().getFirst("username");
                String password = exchange.getRequest().getHeaders().getFirst("password");
                String role = exchange.getRequest().getHeaders().getFirst("role");

                log.info("Authorization check - Username: {}, Role: {}", username, role);

                // Validate that required headers are present
                if (username == null || password == null || role == null) {
                    log.warn("Missing required headers");
                    exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                    return exchange.getResponse().setComplete();
                }

                // THE FIX: Use Mono.fromCallable with subscribeOn(Schedulers.boundedElastic())
                return Mono.fromCallable(() -> {
                            // This blocking call runs on a separate thread pool
                            return authorizationClient.verifyAuth(username, password, role);
                        })
                        .subscribeOn(Schedulers.boundedElastic()) // ← KEY FIX!
                        .flatMap(response -> {
                            if (response.isAuthenticated()) {
                                log.info("Authorization successful for user: {}", username);
                                return chain.filter(exchange);
                            } else {
                                log.warn("Authorization failed for user: {}. Reason: {}",
                                        username, response.getMessage());
                                exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
                                return exchange.getResponse().setComplete();
                            }
                        })
                        .onErrorResume(e -> {
                            log.error("Error during authorization: {}", e.getMessage());
                            exchange.getResponse().setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
                            return exchange.getResponse().setComplete();
                        });

            } catch (Exception e) {
                log.error("Unexpected error in authorization filter: {}", e.getMessage());
                exchange.getResponse().setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
                return exchange.getResponse().setComplete();
            }
        };
    }
}