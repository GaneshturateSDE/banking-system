package com.bank.apigateway.ratelimit;

import org.jspecify.annotations.NonNull;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Objects;

@Component
public class UserKeyResolver  implements KeyResolver {
    @Override
    public @NonNull Mono<String> resolve(ServerWebExchange exchange) {
        return  Mono.justOrEmpty(exchange.getRequest()
                .getHeaders()
                .getFirst("X-User-Id")).switchIfEmpty(Mono.just(Objects.requireNonNull(exchange.getRequest().getRemoteAddress()).getAddress().getHostAddress()));
    }
}
