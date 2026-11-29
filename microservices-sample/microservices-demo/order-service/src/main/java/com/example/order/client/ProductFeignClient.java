package com.example.order.client;

import com.example.order.dto.ProductDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "product-service")
public interface ProductFeignClient {

    @GetMapping("/products")
    List<ProductDto> getAll();

    @GetMapping("/products/{id}")
    ProductDto getById(@PathVariable("id") Long id);

    @GetMapping("/products/{id}")
    ResponseEntity<ProductDto> getByIdEntity(@PathVariable("id") Long id);

    @PostMapping("/products")
    ProductDto create(@RequestBody ProductDto product);

    @PostMapping("/products")
    ResponseEntity<ProductDto> createEntity(@RequestBody ProductDto product);

    @PutMapping("/products/{id}")
    ProductDto update(@PathVariable("id") Long id, @RequestBody ProductDto product);

    @DeleteMapping("/products/{id}")
    void delete(@PathVariable("id") Long id);

    @DeleteMapping("/products/{id}")
    ResponseEntity<Void> deleteEntity(@PathVariable("id") Long id);
}
