package com.example.order.controller;

import com.example.order.dto.ProductDto;
import com.example.order.service.WebFluxProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/webflux/products")
@RequiredArgsConstructor
public class WebFluxController {

    private final WebFluxProductService service;

    @GetMapping
    public Flux<ProductDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/by-ids")
    public Flux<ProductDto> getByIds(@RequestParam List<Long> ids) {
        return service.getByIds(ids);
    }

    @GetMapping("/{id}")
    public Mono<ProductDto> getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/{id}/entity")
    public Mono<ResponseEntity<ProductDto>> getByIdEntity(@PathVariable Long id) {
        return service.getByIdEntity(id);
    }

    @GetMapping("/{id}/default")
    public Mono<ProductDto> getByIdOrDefault(@PathVariable Long id) {
        return service.getByIdOrDefault(id);
    }

    @PostMapping
    public Mono<ProductDto> create(@RequestBody ProductDto product) {
        return service.create(product);
    }

    @PutMapping("/{id}")
    public Mono<ProductDto> update(@PathVariable Long id, @RequestBody ProductDto product) {
        return service.update(id, product);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {
        return service.delete(id);
    }

    @DeleteMapping("/{id}/entity")
    public Mono<ResponseEntity<Void>> deleteEntity(@PathVariable Long id) {
        return service.deleteEntity(id);
    }
}
