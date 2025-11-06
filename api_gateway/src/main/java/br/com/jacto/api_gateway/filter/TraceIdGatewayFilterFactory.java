package br.com.jacto.api_gateway.filter;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Slf4j
public class TraceIdGatewayFilterFactory extends AbstractGatewayFilterFactory<TraceIdGatewayFilterFactory.Config> {

    private static final String X_TRACE_ID = "X-Trace-ID";

    public TraceIdGatewayFilterFactory() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            ServerHttpRequest request = exchange.getRequest();
            String traceId = request.getHeaders().getFirst(X_TRACE_ID);

            if (traceId == null || traceId.isEmpty()) {
                traceId = UUID.randomUUID().toString();
                log.info("X-Trace-ID not found in header, generated new one: {}", traceId);
            } else {
                log.info("X-Trace-ID found in header: {}", traceId);
            }

            MDC.put(X_TRACE_ID, traceId);

            exchange.getResponse().getHeaders().add(X_TRACE_ID, traceId);

            ServerHttpRequest modifiedRequest = request.mutate()
                    .header(X_TRACE_ID, traceId)
                    .build();

            return chain.filter(exchange.mutate().request(modifiedRequest).build())
                    .doOnSuccess(aVoid -> {
                        log.info("Responding with status: {}", exchange.getResponse().getStatusCode());
                    })
                    .doFinally(signalType -> MDC.remove(X_TRACE_ID));
        };
    }

    public static class Config {
        // Put the configuration properties for your filter here
    }
}