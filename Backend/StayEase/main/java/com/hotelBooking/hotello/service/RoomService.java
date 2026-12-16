package com.hotelBooking.hotello.service;

import com.hotelBooking.hotello.dao.RoomRepository;
import com.hotelBooking.hotello.dto.RoomRequest;
import com.hotelBooking.hotello.dto.RoomResponse;
import com.hotelBooking.hotello.entity.BookingStatus;
import com.hotelBooking.hotello.entity.RoomType;
import com.hotelBooking.hotello.entity.Rooms;
import com.hotelBooking.hotello.exception.DataAlreadyExist;
import com.hotelBooking.hotello.exception.DataMustBeValid;
import com.hotelBooking.hotello.exception.DataNotFound;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RoomService
{
    private final RoomRepository roomRepository;

    public RoomResponse addRoom(RoomRequest roomRequest)
    {
        if(roomRepository.existsByRoomNumber(roomRequest.getRoomNumber()))
            throw new DataAlreadyExist("The room with this room number already exist");

        Rooms rooms = new Rooms();

        rooms.setRoomNumber(roomRequest.getRoomNumber());
        rooms.setCapacity(roomRequest.getCapacity());
        rooms.setDescription(roomRequest.getDescription());
        rooms.setImageUrl(roomRequest.getImageUrl());
        rooms.setRoomType(roomRequest.getRoomType());
        rooms.setPricePerNight(roomRequest.getPricePerNight());

        Rooms savedRooms = roomRepository.save(rooms);


        return new RoomResponse(savedRooms);
    }


    public List<RoomResponse> allRoomsActive()
    {
        List<Rooms> rooms=roomRepository.findAllRooms();
        List<RoomResponse> l = new ArrayList<>();

        if(rooms.isEmpty())
            return l;

        for(Rooms rom:rooms)
        {
            RoomResponse response = new RoomResponse(rom);
            l.add(response);
        }
        return l;


    }

    public List<RoomResponse> allRooms()
    {
        List<Rooms> rooms = roomRepository.findAll();
        List<RoomResponse> l = new ArrayList<>();
        if(rooms.isEmpty())
            return l;


        for(Rooms rom:rooms)
        {
            RoomResponse response = new RoomResponse(rom);
            l.add(response);
        }
        return l;
    }

    @Transactional(readOnly = true)
    public RoomResponse findById(Long id)
    {
        Rooms rooms = roomRepository.findById(id).orElseThrow(()->new DataNotFound("no room found!!"));

        RoomResponse response = new RoomResponse(rooms);
        return response;
    }

    @Transactional
    public RoomResponse updateRoom(Long id,RoomRequest roomRequest)
    {
        Rooms room = roomRepository.findByIdForUpdate(id).orElseThrow(()->new DataNotFound("no room found"));


           Optional<Rooms> or = roomRepository.findByRoomNumber(roomRequest.getRoomNumber());

           if(!(or.isEmpty()) && !((or.get().getId()).equals(id)))
               throw new DataAlreadyExist("the room with this roomno already exist");



            room.setRoomNumber(roomRequest.getRoomNumber());
            room.setRoomType(roomRequest.getRoomType());
            room.setCapacity(roomRequest.getCapacity());
            room.setDescription(roomRequest.getDescription());
            room.setImageUrl(roomRequest.getImageUrl());
            room.setPricePerNight(roomRequest.getPricePerNight());
            if(roomRequest.getActive()!=null)
            {
                room.setActive(roomRequest.getActive());
            }
            roomRepository.save(room);

        RoomResponse roomResponse = new RoomResponse(room);
        return roomResponse;
    }

    @Transactional
    public RoomResponse deactivateRoom(Long id)
    {
        Rooms room = roomRepository.findByIdForUpdate(id).orElseThrow(()->new DataNotFound("no room found"));

        room.setActive(false);

        roomRepository.save(room);

        RoomResponse roomResponse = new RoomResponse(room);
        return roomResponse;

    }

    public List<RoomResponse> findAllAvailiableRooms(LocalDate checkIn , LocalDate checkOut, Integer guests, RoomType roomType)
    {
        if( guests==null||guests <=0 )
            throw new DataMustBeValid("Enter the correct number of guests!");

        if(checkIn == null || checkOut ==null)
            throw new DataMustBeValid("Enter the correct date");

        if(!(checkOut.isAfter(checkIn)))
            throw new DataMustBeValid("The checkout date must be after the checkin date");

        if(checkIn.isBefore(LocalDate.now()))
            throw new DataMustBeValid("The checkin date could not be in the past");



        List<Rooms> rooms = roomRepository.findAllAvailableRooms(checkIn,checkOut,guests,roomType, BookingStatus.CANCELLED);
        List<RoomResponse> available = new ArrayList<>();
        for (Rooms rm : rooms)
        {
            RoomResponse roomResponse = new RoomResponse(rm);
            available.add(roomResponse);
        }
        return available;
    }

    @Transactional
    public RoomResponse activateRoom(Long id)
    {
        Rooms room = roomRepository.findByIdForUpdate(id).orElseThrow(()->new DataNotFound("no room found"));

        room.setActive(true);

        roomRepository.save(room);

        RoomResponse roomResponse = new RoomResponse(room);
        return roomResponse;

    }

}
