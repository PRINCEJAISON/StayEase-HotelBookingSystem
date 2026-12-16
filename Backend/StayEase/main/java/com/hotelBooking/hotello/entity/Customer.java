package com.hotelBooking.hotello.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jdk.jfr.Unsigned;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "customers")
public class Customer
{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "cid")
    @SequenceGenerator(name = "cid",initialValue = 1000,allocationSize = 10)
    private Long id;

    @Column(nullable = false)
    @NotBlank
    @NotNull
    private String name;
    @Column(nullable = false,unique = true)
    @Email
    @NotBlank
    @NotNull
    private String email;
    @Column(nullable = false)
    @NotBlank
    @NotNull
    private String phone;

    @OneToMany(mappedBy = "customer")
    private List<Booking> bookings = new ArrayList<>();
}

