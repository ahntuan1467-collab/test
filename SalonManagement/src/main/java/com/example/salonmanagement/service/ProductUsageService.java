package com.example.salonmanagement.service;

import com.example.salonmanagement.dto.ProductUsageDTO;
import com.example.salonmanagement.entity.ProductUsageEntity;
import com.example.salonmanagement.exception.ResourceNotFoundException;
import com.example.salonmanagement.repository.ProductUsageRepository;
import com.example.salonmanagement.util.ProductUsageMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductUsageService {

    private final ProductUsageRepository repo;

    public List<ProductUsageDTO> getAllProductUsage() {
        return repo.findAll().stream().map(ProductUsageMapper::toDTO).toList();
    }

    public ProductUsageDTO getById(Long id) {
        ProductUsageEntity e = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy ProductUsage ID: " + id));
        return ProductUsageMapper.toDTO(e);
    }

    public ProductUsageDTO create(ProductUsageDTO dto) {
        ProductUsageEntity ent = ProductUsageMapper.toEntity(dto);
        return ProductUsageMapper.toDTO(repo.save(ent));
    }

    public ProductUsageDTO update(Long id, ProductUsageDTO dto) {
        ProductUsageEntity existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy ProductUsage ID: " + id));
        existing.setProductName(dto.getProductName());
        existing.setQuantity(dto.getQuantity());
        existing.setServiceId(dto.getServiceId());
        return ProductUsageMapper.toDTO(repo.save(existing));
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) throw new ResourceNotFoundException("Không tìm thấy ProductUsage ID: " + id);
        repo.deleteById(id);
    }
}
