package com.hotelBooking.hotello.dao;

import com.hotelBooking.hotello.entity.BookingStatus;
import com.hotelBooking.hotello.entity.RoomType;
import com.hotelBooking.hotello.entity.Rooms;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface RoomRepository extends JpaRepository<Rooms,Long>
{
    @Query("select count(r)>0 from Rooms r where r.roomNumber=?1 ")
    boolean existsByRoomNumber(String roomNumber);

    @Query("select r from Rooms r where r.active=true")
    List<Rooms> findAllRooms();

    @Query("select r from Rooms r where r.roomNumber=?1")
    Optional<Rooms> findByRoomNumber(String roomNumber);


    @Query("select r from Rooms r where r.id not in (select b.room.id from Booking b where  (b.checkIn < ?2) and (b.checkOut > ?1) and b.bookingStatus !=?5) and r.capacity>=?3 and (?4 is null or  r.roomType=?4) and r.active=true ")
    List<Rooms> findAllAvailableRooms(LocalDate checkinDate, LocalDate checkOutDate, Integer noOfGuests, RoomType type, BookingStatus bookingStatus);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select r from Rooms r where r.id=?1")
    Optional<Rooms> findByIdForUpdate(Long id);


}
