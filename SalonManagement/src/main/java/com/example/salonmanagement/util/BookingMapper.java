package com.example.salonmanagement.util;

import com.example.salonmanagement.dto.BookingDTO;
import com.example.salonmanagement.entity.BookingEntity;

public class BookingMapper {
    public static BookingDTO toDTO(BookingEntity e) {
        if (e == null) return null;
        return BookingDTO.builder()
                .id(e.getId())
                .date(e.getDate())
                .timeSlot(e.getTimeSlot())
                .status(e.getStatus())
                .customerId(e.getCustomerId())
                .serviceId(e.getServiceId())
                .build();
    }

    public static BookingEntity toEntity(BookingDTO dto) {
        if (dto == null) return null;
        return BookingEntity.builder()
                .id(dto.getId())
                .date(dto.getDate())
                .timeSlot(dto.getTimeSlot())
                .status(dto.getStatus())
                .customerId(dto.getCustomerId())
                .serviceId(dto.getServiceId())
                .build();
    }
}
