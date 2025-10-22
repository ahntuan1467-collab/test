package com.example.salonmanagement.service;

import com.example.salonmanagement.dto.PaymentDTO;
import com.example.salonmanagement.entity.PaymentEntity;
import com.example.salonmanagement.exception.ResourceNotFoundException;
import com.example.salonmanagement.repository.PaymentRepository;
import com.example.salonmanagement.util.PaymentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository repo;

    public List<PaymentDTO> getAllPayments() {
        return repo.findAll().stream().map(PaymentMapper::toDTO).toList();
    }

    public PaymentDTO getPaymentById(Long id) {
        PaymentEntity e = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy payment ID: " + id));
        return PaymentMapper.toDTO(e);
    }

    public PaymentDTO createPayment(PaymentDTO dto) {
        PaymentEntity ent = PaymentMapper.toEntity(dto);
        return PaymentMapper.toDTO(repo.save(ent));
    }

    public PaymentDTO updatePayment(Long id, PaymentDTO dto) {
        PaymentEntity existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy payment ID: " + id));
        existing.setAmount(dto.getAmount());
        existing.setDate(dto.getDate());
        existing.setMethod(dto.getMethod());
        existing.setBookingId(dto.getBookingId());
        return PaymentMapper.toDTO(repo.save(existing));
    }

    public void deletePayment(Long id) {
        if (!repo.existsById(id))
            throw new ResourceNotFoundException("Không tìm thấy payment ID: " + id);
        repo.deleteById(id);
    }
}
