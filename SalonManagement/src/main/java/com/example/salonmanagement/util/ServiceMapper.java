package com.example.salonmanagement.util;

import com.example.salonmanagement.dto.ServiceDTO;
import com.example.salonmanagement.entity.ServiceEntity;
import org.springframework.stereotype.Component;

@Component
public class ServiceMapper {

    public ServiceDTO toDTO(ServiceEntity entity) {
        if (entity == null) return null;

        return ServiceDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .category(entity.getCategory())
                .price(entity.getPrice())
                .duration(entity.getDuration()) // ✅ Integer → Integer
                .description(entity.getDescription())
                .build();
    }

    public ServiceEntity toEntity(ServiceDTO dto) {
        if (dto == null) return null;

        return ServiceEntity.builder()
                .id(dto.getId())
                .name(dto.getName())
                .category(dto.getCategory())
                .price(dto.getPrice())
                .duration(dto.getDuration()) // ✅ Integer → Integer
                .description(dto.getDescription())
                .build();
    }
}
