package com.example.order.controller;

import com.example.order.dto.ProductDto;
import com.example.order.service.RestTemplateProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/resttemplate/products")
@RequiredArgsConstructor
public class RestTemplateController {

    private final RestTemplateProductService service;

    @GetMapping
    public List<ProductDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/array")
    public List<ProductDto> getAllAsArray() {
        return service.getAllAsArray();
    }

    @GetMapping("/headers")
    public HttpHeaders headers() {
        return service.headers();
    }

    @GetMapping("/allowed")
    public Set<HttpMethod> allowedMethods() {
        return service.allowedMethods();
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
    public void update(@PathVariable Long id, @RequestBody ProductDto product) {
        service.update(id, product);
    }

    @PutMapping("/{id}/exchange")
    public ProductDto updateExchange(@PathVariable Long id, @RequestBody ProductDto product) {
        return service.updateExchange(id, product);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @DeleteMapping("/{id}/exchange")
    public ResponseEntity<Void> deleteExchange(@PathVariable Long id) {
        return service.deleteExchange(id);
    }
}
