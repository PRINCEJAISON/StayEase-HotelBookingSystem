package com.hotelBooking.hotello.dto;

import com.hotelBooking.hotello.entity.Booking;
import com.hotelBooking.hotello.entity.BookingStatus;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
public class BookingResponse
{
    private Long id;

    private CustomerResponse customer;

    private BookingRoomResponse room;

    private LocalDate checkIn;

    private LocalDate checkOut;

    private Integer noOfGuests;

    private BigDecimal totalAmount;

    private LocalDateTime bookingDate;

    private BookingStatus status;

    public BookingResponse(Booking booking)
    {
        this.id=booking.getId();
        this.customer = new CustomerResponse(booking.getCustomer());
        this.room = new BookingRoomResponse(booking.getRoom());
        this.checkIn=booking.getCheckIn();
        this.checkOut=booking.getCheckOut();
        this.noOfGuests=booking.getNumberOfGuests();
        this.totalAmount=booking.getTotalAmount();
        this.status=booking.getBookingStatus();
        this.bookingDate=booking.getBookingDate();

    }
}
