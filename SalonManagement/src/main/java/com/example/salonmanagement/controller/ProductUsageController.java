package com.example.salonmanagement.controller;

import com.example.salonmanagement.dto.ProductUsageDTO;
import com.example.salonmanagement.service.ProductUsageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-usage")
@RequiredArgsConstructor
public class ProductUsageController {

    private final ProductUsageService service;

    @GetMapping
    public List<ProductUsageDTO> getAll() {
        return service.getAllProductUsage();
    }

    @GetMapping("/{id}")
    public ProductUsageDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ProductUsageDTO create(@Valid @RequestBody ProductUsageDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public ProductUsageDTO update(@PathVariable Long id, @Valid @RequestBody ProductUsageDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
