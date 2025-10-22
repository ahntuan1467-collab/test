package com.example.salonmanagement.util;

import com.example.salonmanagement.dto.EmployeeDTO;
import com.example.salonmanagement.entity.EmployeeEntity;

public class EmployeeMapper {
    public static EmployeeDTO toDTO(EmployeeEntity e) {
        if (e == null) return null;
        return EmployeeDTO.builder()
                .id(e.getId())
                .name(e.getName())
                .position(e.getPosition())
                .phone(e.getPhone())
                .salary(e.getSalary())
                .build();
    }

    public static EmployeeEntity toEntity(EmployeeDTO dto) {
        if (dto == null) return null;
        return EmployeeEntity.builder()
                .id(dto.getId())
                .name(dto.getName())
                .position(dto.getPosition())
                .phone(dto.getPhone())
                .salary(dto.getSalary())
                .build();
    }
}
