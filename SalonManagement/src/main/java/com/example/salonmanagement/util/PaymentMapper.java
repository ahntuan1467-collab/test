package com.example.salonmanagement.util;

import com.example.salonmanagement.dto.PaymentDTO;
import com.example.salonmanagement.entity.PaymentEntity;

public class PaymentMapper {
    public static PaymentDTO toDTO(PaymentEntity e) {
        if (e == null) return null;
        return PaymentDTO.builder()
                .id(e.getId())
                .amount(e.getAmount())
                .date(e.getDate())
                .method(e.getMethod())
                .bookingId(e.getBookingId())
                .build();
    }

    public static PaymentEntity toEntity(PaymentDTO dto) {
        if (dto == null) return null;
        return PaymentEntity.builder()
                .id(dto.getId())
                .amount(dto.getAmount())
                .date(dto.getDate())
                .method(dto.getMethod())
                .bookingId(dto.getBookingId())
                .build();
    }
}
