package com.hotelBooking.hotello.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "bookings")
public class Booking
{
    @Id
    @GeneratedValue(strategy= GenerationType.SEQUENCE,generator = "bookid")
    @SequenceGenerator(name = "bookid", initialValue = 2000,allocationSize = 10)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id",nullable = false)
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "room_id",nullable = false)
    private Rooms room;

    @Column(nullable = false)
    private LocalDate checkIn;

    @Column(nullable = false)
    private LocalDate checkOut;

    @Positive
    @NotNull
    @Column(nullable = false)
    private Integer numberOfGuests;

    @Column(precision = 10,scale = 2,nullable = false)
    private BigDecimal totalAmount;

    @CreationTimestamp
    private LocalDateTime bookingDate;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus = BookingStatus.CONFIRMED;
}
