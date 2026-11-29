package com.example.order.controller;

import com.example.order.dto.ProductDto;
import com.example.order.service.RestClientProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restclient/products")
@RequiredArgsConstructor
public class RestClientController {

    private final RestClientProductService service;

    @GetMapping
    public List<ProductDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ProductDto getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/{id}/entity")
    public ResponseEntity<ProductDto> getByIdEntity(@PathVariable Long id) {
        return service.getByIdEntity(id);
    }

    @PostMapping
    public ProductDto create(@RequestBody ProductDto product) {
        return service.create(product);
    }

    @PostMapping("/entity")
    public ResponseEntity<ProductDto> createEntity(@RequestBody ProductDto product) {
        return service.createEntity(product);
    }

    @PutMapping("/{id}")
    public ProductDto update(@PathVariable Long id, @RequestBody ProductDto product) {
        return service.update(id, product);
    }

    @PutMapping("/{id}/exchange")
    public ProductDto updateExchange(@PathVariable Long id, @RequestBody ProductDto product) {
        return service.updateExchange(id, product);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @DeleteMapping("/{id}/entity")
    public ResponseEntity<Void> deleteEntity(@PathVariable Long id) {
        return service.deleteEntity(id);
    }
}
