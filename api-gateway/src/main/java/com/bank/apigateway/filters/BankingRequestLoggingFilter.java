package com.bank.apigateway.filters;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@Slf4j
public class BankingRequestLoggingFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        long startTime = System.currentTimeMillis();
        String requestId= UUID.randomUUID().toString();
        exchange.getResponse().getHeaders().add("x-Request-id", requestId);
        String path = exchange.getRequest().getURI().getPath();
        String method= exchange.getRequest().getMethod().name();
        String user= exchange.getRequest().getHeaders().getFirst("x-User-Id");
        log.info("[REQ] id={} user={} {} {}", requestId, user, method, path);
        return chain.filter(exchange).doOnSuccess(res->{
            long timeTaken = System.currentTimeMillis()-startTime;
            log.info("[RES] id={} status={} time={}ms ", requestId, exchange.getResponse().getStatusCode(), timeTaken);

        }).doOnError(err->{
            long timeTaken = System.currentTimeMillis()-startTime;
            log.error("[ERROR] id={} {} {} time={}ms error={}", requestId,method,path, timeTaken,err.getMessage());
        });
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
