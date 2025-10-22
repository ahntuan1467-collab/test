package com.example.salonmanagement.controller;

import com.example.salonmanagement.dto.PaymentDTO;
import com.example.salonmanagement.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService service;

    @GetMapping
    public List<PaymentDTO> getAll() {
        return service.getAllPayments();
    }

    @GetMapping("/{id}")
    public PaymentDTO getById(@PathVariable Long id) {
        return service.getPaymentById(id);
    }

    @PostMapping
    public PaymentDTO create(@Valid @RequestBody PaymentDTO dto) {
        return service.createPayment(dto);
    }

    @PutMapping("/{id}")
    public PaymentDTO update(@PathVariable Long id, @Valid @RequestBody PaymentDTO dto) {
        return service.updatePayment(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deletePayment(id);
        return ResponseEntity.noContent().build();
    }
}
