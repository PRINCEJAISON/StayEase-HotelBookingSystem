package com.hotelBooking.hotello.dto;

import com.hotelBooking.hotello.entity.RoomType;
import com.hotelBooking.hotello.entity.Rooms;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class BookingRoomResponse
{
    private Long id;

    private String roomNumber;

    private RoomType roomType;

    private BigDecimal pricePerNight;

    public BookingRoomResponse(Rooms room)
    {
        this.id=room.getId();
        this.roomNumber=room.getRoomNumber();
        this.roomType=room.getRoomType();
        this.pricePerNight=room.getPricePerNight();
    }

}
