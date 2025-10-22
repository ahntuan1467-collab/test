package com.example.salonmanagement.service;

import com.example.salonmanagement.dto.BookingDTO;
import com.example.salonmanagement.entity.BookingEntity;
import com.example.salonmanagement.exception.ResourceNotFoundException;
import com.example.salonmanagement.repository.BookingRepository;
import com.example.salonmanagement.util.BookingMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository repo;

    public List<BookingDTO> getAllBookings() {
        return repo.findAll().stream().map(BookingMapper::toDTO).toList();
    }

    public BookingDTO getBookingById(Long id) {
        BookingEntity e = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy booking ID: " + id));
        return BookingMapper.toDTO(e);
    }

    public BookingDTO createBooking(BookingDTO dto) {
        BookingEntity ent = BookingMapper.toEntity(dto);
        return BookingMapper.toDTO(repo.save(ent));
    }

    public BookingDTO updateBooking(Long id, BookingDTO dto) {
        BookingEntity existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy booking ID: " + id));
        existing.setDate(dto.getDate());
        existing.setTimeSlot(dto.getTimeSlot());
        existing.setStatus(dto.getStatus());
        existing.setCustomerId(dto.getCustomerId());
        existing.setServiceId(dto.getServiceId());
        return BookingMapper.toDTO(repo.save(existing));
    }

    public void deleteBooking(Long id) {
        if (!repo.existsById(id))
            throw new ResourceNotFoundException("Không tìm thấy booking ID: " + id);
        repo.deleteById(id);
    }
}
