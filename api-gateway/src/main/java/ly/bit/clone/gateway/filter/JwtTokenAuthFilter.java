package ly.bit.clone.gateway.filter;


import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class JwtTokenAuthFilter implements GlobalFilter, Ordered {
    private final WebClient webClient;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();

        if (requiresAuthorization(request)) {
            String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
            return webClient.get()
                    .uri("lb://auth-service/api/v1/auth/authorize")
                    .header(HttpHeaders.AUTHORIZATION, authHeader)
                    .retrieve()
                    .toBodilessEntity()
                    .flatMap(response -> response.getStatusCode().is2xxSuccessful()
                            ? chain.filter(exchange)
                            : complete(exchange.getResponse(), HttpStatus.valueOf(response.getStatusCode().value())));
        }

        return chain.filter(exchange);
    }

    private boolean requiresAuthorization(ServerHttpRequest request) {
        return !request.getURI().getPath().startsWith("/auth");
    }

    private Mono<Void> complete(ServerHttpResponse response, HttpStatus status) {
        response.setStatusCode(status);
        return response.setComplete();
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
