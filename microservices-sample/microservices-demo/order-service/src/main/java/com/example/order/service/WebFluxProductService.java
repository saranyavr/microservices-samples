package com.example.order.service;

import com.example.order.dto.ProductDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class WebFluxProductService {

    private final WebClient webClient;

    public Flux<ProductDto> getAll() {
        return webClient.get()
                .uri("/products")
                .retrieve()
                .bodyToFlux(ProductDto.class);
    }

    public Mono<ProductDto> getById(Long id) {
        return webClient.get()
                .uri("/products/{id}", id)
                .retrieve()
                .bodyToMono(ProductDto.class);
    }

    public Mono<ResponseEntity<ProductDto>> getByIdEntity(Long id) {
        return webClient.get()
                .uri("/products/{id}", id)
                .retrieve()
                .toEntity(ProductDto.class);
    }

    public Mono<ProductDto> getByIdOrDefault(Long id) {
        return getById(id).onErrorResume(e -> Mono.just(new ProductDto(id, "unavailable", 0.0)));
    }

    public Flux<ProductDto> getByIds(Iterable<Long> ids) {
        return Flux.fromIterable(ids).flatMap(this::getById);
    }

    public Mono<ProductDto> create(ProductDto product) {
        return webClient.post()
                .uri("/products")
                .bodyValue(product)
                .retrieve()
                .bodyToMono(ProductDto.class);
    }

    public Mono<ProductDto> update(Long id, ProductDto product) {
        return webClient.put()
                .uri("/products/{id}", id)
                .bodyValue(product)
                .retrieve()
                .bodyToMono(ProductDto.class);
    }

    public Mono<Void> delete(Long id) {
        return webClient.delete()
                .uri("/products/{id}", id)
                .retrieve()
                .bodyToMono(Void.class);
    }

    public Mono<ResponseEntity<Void>> deleteEntity(Long id) {
        return webClient.delete()
                .uri("/products/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
