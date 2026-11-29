package com.example.order.service;

import com.example.order.dto.ProductDto;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RestClientProductService {

    private final RestClient restClient;

    public List<ProductDto> getAll() {
        return restClient.get()
                .uri("/products")
                .retrieve()
                .body(new ParameterizedTypeReference<List<ProductDto>>() {});
    }

    public ProductDto getById(Long id) {
        return restClient.get()
                .uri("/products/{id}", id)
                .retrieve()
                .body(ProductDto.class);
    }

    public ResponseEntity<ProductDto> getByIdEntity(Long id) {
        return restClient.get()
                .uri("/products/{id}", id)
                .retrieve()
                .toEntity(ProductDto.class);
    }

    public ProductDto create(ProductDto product) {
        return restClient.post()
                .uri("/products")
                .body(product)
                .retrieve()
                .body(ProductDto.class);
    }

    public ResponseEntity<ProductDto> createEntity(ProductDto product) {
        return restClient.post()
                .uri("/products")
                .body(product)
                .retrieve()
                .toEntity(ProductDto.class);
    }

    public ProductDto update(Long id, ProductDto product) {
        return restClient.put()
                .uri("/products/{id}", id)
                .body(product)
                .retrieve()
                .body(ProductDto.class);
    }

    public ProductDto updateExchange(Long id, ProductDto product) {
        return restClient.put()
                .uri("/products/{id}", id)
                .body(product)
                .exchange((request, response) -> response.bodyTo(ProductDto.class));
    }

    public void delete(Long id) {
        restClient.delete()
                .uri("/products/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }

    public ResponseEntity<Void> deleteEntity(Long id) {
        return restClient.delete()
                .uri("/products/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
