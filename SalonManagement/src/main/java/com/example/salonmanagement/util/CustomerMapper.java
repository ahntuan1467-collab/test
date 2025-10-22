package com.example.salonmanagement.util;

import com.example.salonmanagement.dto.CustomerDTO;
import com.example.salonmanagement.entity.CustomerEntity;

public class CustomerMapper {
    public static CustomerDTO toDTO(CustomerEntity entity) {
        if (entity == null) return null;
        return CustomerDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .phone(entity.getPhone())
                .email(entity.getEmail())
                .memberType(entity.getMemberType())
                .loyaltyPoints(entity.getLoyaltyPoints())
                .build();
    }

    public static CustomerEntity toEntity(CustomerDTO dto) {
        if (dto == null) return null;
        return CustomerEntity.builder()
                .id(dto.getId())
                .name(dto.getName())
                .phone(dto.getPhone())
                .email(dto.getEmail())
                .memberType(dto.getMemberType())
                .loyaltyPoints(dto.getLoyaltyPoints())
                .build();
    }
}
