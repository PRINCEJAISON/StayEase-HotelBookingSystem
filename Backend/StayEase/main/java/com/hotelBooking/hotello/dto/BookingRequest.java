package com.hotelBooking.hotello.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class BookingRequest
{
    @NotNull
    @Positive
    private Long customerId;

    @NotNull
    @Positive
    private Long roomId;

    @NotNull
    @FutureOrPresent
    private LocalDate checkIn;

    @NotNull
    @Future
    private LocalDate checkOut;

    @NotNull
    @Min(1)
    private Integer numberOfGuests;
}
