package com.hotelBooking.hotello.dto;

import com.hotelBooking.hotello.entity.RoomType;
import com.hotelBooking.hotello.entity.Rooms;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class RoomResponse
{
    private Long id;

    private String roomNumber;

    private RoomType roomType;

    private BigDecimal pricePerNight;

    private Integer capacity;

    private String description;

    private String imageUrl;

    private Boolean active;

    public RoomResponse(Rooms rooms)
    {
        this.id = rooms.getId();
        this.roomNumber = rooms.getRoomNumber();
        this.roomType = rooms.getRoomType();
        this.capacity = rooms.getCapacity();
        this.pricePerNight=rooms.getPricePerNight();
        this.description=rooms.getDescription();
        this.imageUrl=rooms.getImageUrl();
        this.active=rooms.getActive();
    }
}
