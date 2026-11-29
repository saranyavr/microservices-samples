package com.example.order.service;

import com.example.order.dto.ProductDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WebClientProductService {

    private final WebClient webClient;

    public List<ProductDto> getAll() {
        return webClient.get()
                .uri("/products")
                .retrieve()
                .bodyToFlux(ProductDto.class)
                .collectList()
                .block();
    }

    public ProductDto getById(Long id) {
        return webClient.get()
                .uri("/products/{id}", id)
                .retrieve()
                .bodyToMono(ProductDto.class)
                .block();
    }

    public ResponseEntity<ProductDto> getByIdEntity(Long id) {
        return webClient.get()
                .uri("/products/{id}", id)
                .retrieve()
                .toEntity(ProductDto.class)
                .block();
    }

    public ProductDto create(ProductDto product) {
        return webClient.post()
                .uri("/products")
                .bodyValue(product)
                .retrieve()
                .bodyToMono(ProductDto.class)
                .block();
    }

    public ProductDto update(Long id, ProductDto product) {
        return webClient.put()
                .uri("/products/{id}", id)
                .bodyValue(product)
                .retrieve()
                .bodyToMono(ProductDto.class)
                .block();
    }

    public ProductDto updateExchange(Long id, ProductDto product) {
        return webClient.put()
                .uri("/products/{id}", id)
                .bodyValue(product)
                .exchangeToMono(response -> response.bodyToMono(ProductDto.class))
                .block();
    }

    public void delete(Long id) {
        webClient.delete()
                .uri("/products/{id}", id)
                .retrieve()
                .bodyToMono(Void.class)
                .block();
    }

    public ResponseEntity<Void> deleteEntity(Long id) {
        return webClient.delete()
                .uri("/products/{id}", id)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
