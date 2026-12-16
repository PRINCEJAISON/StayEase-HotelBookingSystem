package com.hotelBooking.hotello.dao;

import com.hotelBooking.hotello.entity.Booking;
import com.hotelBooking.hotello.entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Long>
{


    @Query("select count(b)>0 from Booking b where b.room.id=?1 and b.checkOut > ?2 and b.checkIn < ?3 and b.bookingStatus !=?4")
    Boolean existsConflictBooking(Long roomId, LocalDate checkin, LocalDate checkout, BookingStatus status);

    List<Booking> findByCustomerId(Long customerId);
}
