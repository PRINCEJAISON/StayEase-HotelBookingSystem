package com.hotelBooking.hotello.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "rooms")
public class Rooms
{
    @Id
    @GeneratedValue(strategy= GenerationType.SEQUENCE,generator = "roomid")
    @SequenceGenerator(name = "roomid", initialValue = 100,allocationSize = 10)
    private Long id;
    @Column(unique = true,nullable = false)
    @Size(min = 2,max = 20)
    private String roomNumber;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private RoomType roomType;
    @Positive
    @Digits(integer = 8,fraction = 2)
    @Column(precision = 10,scale = 2,nullable = false)
    private BigDecimal pricePerNight;

    @Column(nullable = false)
    @Min(1)
    private Integer capacity;

    private String description;
    private String imageUrl;

    @NotNull
    private Boolean active=true;

    @OneToMany(mappedBy = "room" )
    private List<Booking> bookings = new ArrayList<>();
}
