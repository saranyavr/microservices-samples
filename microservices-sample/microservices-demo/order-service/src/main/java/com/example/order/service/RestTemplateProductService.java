package com.example.order.service;

import com.example.order.dto.ProductDto;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class RestTemplateProductService {

    private static final String URL = "http://product-service/products";

    private final RestTemplate restTemplate;

    public List<ProductDto> getAll() {
        return restTemplate.exchange(URL, HttpMethod.GET, null,
                new ParameterizedTypeReference<List<ProductDto>>() {}).getBody();
    }

    public List<ProductDto> getAllAsArray() {
        return Arrays.asList(restTemplate.getForObject(URL, ProductDto[].class));
    }

    public ProductDto getById(Long id) {
        return restTemplate.getForObject(URL + "/{id}", ProductDto.class, id);
    }

    public ResponseEntity<ProductDto> getByIdEntity(Long id) {
        return restTemplate.getForEntity(URL + "/{id}", ProductDto.class, id);
    }

    public ProductDto create(ProductDto product) {
        return restTemplate.postForObject(URL, product, ProductDto.class);
    }

    public ResponseEntity<ProductDto> createEntity(ProductDto product) {
        return restTemplate.postForEntity(URL, product, ProductDto.class);
    }

    public void update(Long id, ProductDto product) {
        restTemplate.put(URL + "/{id}", product, id);
    }

    public ProductDto updateExchange(Long id, ProductDto product) {
        return restTemplate.exchange(URL + "/{id}", HttpMethod.PUT, new HttpEntity<>(product),
                ProductDto.class, id).getBody();
    }

    public void delete(Long id) {
        restTemplate.delete(URL + "/{id}", id);
    }

    public ResponseEntity<Void> deleteExchange(Long id) {
        return restTemplate.exchange(URL + "/{id}", HttpMethod.DELETE, null, Void.class, id);
    }

    public HttpHeaders headers() {
        return restTemplate.headForHeaders(URL);
    }

    public Set<HttpMethod> allowedMethods() {
        return restTemplate.optionsForAllow(URL);
    }
}
