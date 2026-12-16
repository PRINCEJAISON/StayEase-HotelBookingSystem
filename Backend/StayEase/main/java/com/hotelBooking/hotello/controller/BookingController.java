package com.hotelBooking.hotello.controller;

import com.hotelBooking.hotello.dto.BookingRequest;
import com.hotelBooking.hotello.dto.BookingResponse;
import com.hotelBooking.hotello.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequiredArgsConstructor
@RequestMapping("api/room")
public class BookingController
{
    private final BookingService bookingService;

    @PostMapping("book")
    public ResponseEntity<BookingResponse>  createBooking(@Valid @RequestBody BookingRequest bookingRequest)
    {
        BookingResponse booked = bookingService.createBooking(bookingRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(booked);
    }

    @GetMapping("bookings")
    public ResponseEntity<List<BookingResponse>> retrieveAllBookings()
    {
        List<BookingResponse> bookings = bookingService.getAllBookings();
        return ResponseEntity.status(HttpStatus.OK).body(bookings);
    }

    @GetMapping("/booking/find/{id}")
    public ResponseEntity<BookingResponse> findBookingById(@PathVariable Long id)
    {
        BookingResponse booked = bookingService.findBookingById(id);
        return  ResponseEntity.status(HttpStatus.OK).body(booked);
    }

    @GetMapping("find/bookings/{id}")
    public ResponseEntity<List<BookingResponse>> findAllCustomerBookings(@PathVariable Long id)
    {
        List<BookingResponse> bookings = bookingService.findAllCustomerBookings(id);
        return ResponseEntity.status(HttpStatus.OK).body(bookings);
    }

    @PatchMapping("bookings/{id}/cancel")
    public ResponseEntity<BookingResponse> cancelBooking(@PathVariable Long id)
    {
        BookingResponse bookingResponse = bookingService.cancelBooking(id);
        return ResponseEntity.status(HttpStatus.OK).body(bookingResponse);
    }

    @PatchMapping("bookings/{id}/complete")
    public ResponseEntity<BookingResponse> completeBooking(@PathVariable Long id)
    {
        BookingResponse bookingResponse = bookingService.stayOver(id);
        return ResponseEntity.status(HttpStatus.OK).body(bookingResponse);
    }
}
