package com.example.salonmanagement.controller;

import com.example.salonmanagement.dto.ServiceDTO;
import com.example.salonmanagement.service.ServiceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@RequiredArgsConstructor
public class ServiceController {

    private final ServiceService service;

    @GetMapping
    public List<ServiceDTO> getAll() {
        return service.getAllServices();
    }

    @GetMapping("/{id}")
    public ServiceDTO getById(@PathVariable Long id) {
        return service.getServiceById(id);
    }

    @PostMapping
    public ServiceDTO create(@Valid @RequestBody ServiceDTO dto) {
        return service.createService(dto);
    }

    @PutMapping("/{id}")
    public ServiceDTO update(@PathVariable Long id, @Valid @RequestBody ServiceDTO dto) {
        return service.updateService(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteService(id);
        return ResponseEntity.noContent().build();
    }
}
