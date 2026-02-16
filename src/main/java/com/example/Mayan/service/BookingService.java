package com.example.Mayan.service;

import com.example.Mayan.dto.BookingCreateDTO;
import com.example.Mayan.entity.Booking;
import com.example.Mayan.entity.Property;
import com.example.Mayan.entity.User;
import com.example.Mayan.enums.BookingStatusEnum;
import com.example.Mayan.enums.BookingTypeEnum;
import com.example.Mayan.repository.BookingRepository;
import com.example.Mayan.repository.PropertyRepository;
import com.example.Mayan.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepo;
    private final UserRepository userRepo;
    private final PropertyRepository propertyRepo;

    public Booking create(BookingCreateDTO dto) {

        User user = userRepo.findById(dto.userId)
                .orElseThrow(() -> new RuntimeException("Invalid User"));

        Property property = propertyRepo.findById(dto.propertyId)
                .orElseThrow(() -> new RuntimeException("Invalid Property"));

        Booking booking = Booking.builder()
                .bookingReference("MAYAN-" + System.currentTimeMillis())
                .customerName(dto.customerName)
                .customerEmail(dto.customerEmail)
                .customerPhone(dto.customerPhone)
                .baseAmount(dto.baseAmount)
                .totalAmount(dto.baseAmount)
                .bookingStatus(BookingStatusEnum.PENDING)
                .bookingType(BookingTypeEnum.PROPERTY)
                .user(user)
                .property(property)
                .build();

        return bookingRepo.save(booking);
    }

    public List<Booking> getAll() {
        return bookingRepo.findAll();
    }

    public Booking getById(Long id) {
        return bookingRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    public void delete(Long id) {
        bookingRepo.deleteById(id);
    }
}

