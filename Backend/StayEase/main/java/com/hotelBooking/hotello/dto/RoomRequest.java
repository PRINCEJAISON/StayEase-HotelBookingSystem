package com.hotelBooking.hotello.dto;

import com.hotelBooking.hotello.entity.RoomType;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class RoomRequest
{
    @NotBlank
    @Size(min = 2,max = 20)
    private String roomNumber;

    @NotNull
    private RoomType roomType;

    @Positive
    @NotNull
    @Digits(integer = 8,fraction = 2)
    private BigDecimal pricePerNight;

    @Min(1)
    @NotNull
    private Integer capacity;

    private String description;

    private String imageUrl;

    private Boolean active;

}
