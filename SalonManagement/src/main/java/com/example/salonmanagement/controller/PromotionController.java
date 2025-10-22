package com.example.salonmanagement.controller;

import com.example.salonmanagement.dto.PromotionDTO;
import com.example.salonmanagement.service.PromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/promotions")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService service;

    @GetMapping
    public List<PromotionDTO> getAll() {
        return service.getAllPromotions();
    }

    @GetMapping("/{id}")
    public PromotionDTO getById(@PathVariable Long id) {
        return service.getPromotionById(id);
    }

    @PostMapping
    public PromotionDTO create(@Valid @RequestBody PromotionDTO dto) {
        return service.createPromotion(dto);
    }

    @PutMapping("/{id}")
    public PromotionDTO update(@PathVariable Long id, @Valid @RequestBody PromotionDTO dto) {
        return service.updatePromotion(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deletePromotion(id);
        return ResponseEntity.noContent().build();
    }
}
