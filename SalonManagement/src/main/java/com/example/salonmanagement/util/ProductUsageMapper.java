package com.example.salonmanagement.util;

import com.example.salonmanagement.dto.ProductUsageDTO;
import com.example.salonmanagement.entity.ProductUsageEntity;

public class ProductUsageMapper {
    public static ProductUsageDTO toDTO(ProductUsageEntity e) {
        if (e == null) return null;
        return ProductUsageDTO.builder()
                .id(e.getId())
                .productName(e.getProductName())
                .quantity(e.getQuantity())
                .serviceId(e.getServiceId())
                .build();
    }

    public static ProductUsageEntity toEntity(ProductUsageDTO dto) {
        if (dto == null) return null;
        return ProductUsageEntity.builder()
                .id(dto.getId())
                .productName(dto.getProductName())
                .quantity(dto.getQuantity())
                .serviceId(dto.getServiceId())
                .build();
    }
}
