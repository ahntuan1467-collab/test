package com.example.salonmanagement.service;

import com.example.salonmanagement.dto.PromotionDTO;
import com.example.salonmanagement.entity.PromotionEntity;
import com.example.salonmanagement.exception.ResourceNotFoundException;
import com.example.salonmanagement.repository.PromotionRepository;
import com.example.salonmanagement.util.PromotionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PromotionService {

    private final PromotionRepository repo;

    public List<PromotionDTO> getAllPromotions() {
        return repo.findAll().stream().map(PromotionMapper::toDTO).toList();
    }

    public PromotionDTO getPromotionById(Long id) {
        PromotionEntity e = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy promotion ID: " + id));
        return PromotionMapper.toDTO(e);
    }

    public PromotionDTO createPromotion(PromotionDTO dto) {
        PromotionEntity ent = PromotionMapper.toEntity(dto);
        return PromotionMapper.toDTO(repo.save(ent));
    }

    public PromotionDTO updatePromotion(Long id, PromotionDTO dto) {
        PromotionEntity existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy promotion ID: " + id));
        existing.setCode(dto.getCode());
        existing.setDescription(dto.getDescription());
        existing.setDiscount(dto.getDiscount());
        existing.setStartDate(dto.getStartDate());
        existing.setEndDate(dto.getEndDate());
        return PromotionMapper.toDTO(repo.save(existing));
    }

    public void deletePromotion(Long id) {
        if (!repo.existsById(id))
            throw new ResourceNotFoundException("Không tìm thấy promotion ID: " + id);
        repo.deleteById(id);
    }
}
