package com.example.order.service;

import com.example.order.client.ProductFeignClient;
import com.example.order.dto.ProductDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FeignProductService {

    private final ProductFeignClient client;

    public List<ProductDto> getAll() {
        return client.getAll();
    }

    public ProductDto getById(Long id) {
        return client.getById(id);
    }

    public ResponseEntity<ProductDto> getByIdEntity(Long id) {
        return client.getByIdEntity(id);
    }

    public ProductDto create(ProductDto product) {
        return client.create(product);
    }

    public ResponseEntity<ProductDto> createEntity(ProductDto product) {
        return client.createEntity(product);
    }

    public ProductDto update(Long id, ProductDto product) {
        return client.update(id, product);
    }

    public void delete(Long id) {
        client.delete(id);
    }

    public ResponseEntity<Void> deleteEntity(Long id) {
        return client.deleteEntity(id);
    }
}
