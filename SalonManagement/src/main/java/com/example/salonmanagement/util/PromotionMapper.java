package com.example.salonmanagement.util;

import com.example.salonmanagement.dto.PromotionDTO;
import com.example.salonmanagement.entity.PromotionEntity;

public class PromotionMapper {
    public static PromotionDTO toDTO(PromotionEntity e) {
        if (e == null) return null;
        return PromotionDTO.builder()
                .id(e.getId())
                .code(e.getCode())
                .description(e.getDescription())
                .discount(e.getDiscount())
                .startDate(e.getStartDate())
                .endDate(e.getEndDate())
                .build();
    }

    public static PromotionEntity toEntity(PromotionDTO dto) {
        if (dto == null) return null;
        return PromotionEntity.builder()
                .id(dto.getId())
                .code(dto.getCode())
                .description(dto.getDescription())
                .discount(dto.getDiscount())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .build();
    }
}
