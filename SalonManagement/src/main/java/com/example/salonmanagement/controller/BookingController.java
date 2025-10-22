package com.example.salonmanagement.controller;

import com.example.salonmanagement.dto.BookingDTO;
import com.example.salonmanagement.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService service;

    @GetMapping
    public List<BookingDTO> getAll() {
        return service.getAllBookings();
    }

    @GetMapping("/{id}")
    public BookingDTO getById(@PathVariable Long id) {
        return service.getBookingById(id);
    }

    @PostMapping
    public BookingDTO create(@Valid @RequestBody BookingDTO dto) {
        return service.createBooking(dto);
    }

    @PutMapping("/{id}")
    public BookingDTO update(@PathVariable Long id, @Valid @RequestBody BookingDTO dto) {
        return service.updateBooking(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }
}
