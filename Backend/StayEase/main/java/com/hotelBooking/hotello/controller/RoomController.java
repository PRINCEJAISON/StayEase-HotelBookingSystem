package com.hotelBooking.hotello.controller;

import com.hotelBooking.hotello.dto.RoomRequest;
import com.hotelBooking.hotello.dto.RoomResponse;
import com.hotelBooking.hotello.entity.RoomType;
import com.hotelBooking.hotello.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
@RequiredArgsConstructor
public class RoomController
{
    private final RoomService roomService;

    @PostMapping("/rooms")
    public ResponseEntity<RoomResponse> createRoom(@Valid @RequestBody RoomRequest roomRequest)
    {
        RoomResponse response = roomService.addRoom(roomRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/rooms/all")
    public ResponseEntity<List<RoomResponse>> findAllActiveRooms(@RequestParam(defaultValue = "false") Boolean includeInactive)
    {
        if(includeInactive) {
            List<RoomResponse> responses = roomService.allRooms();
            return ResponseEntity.status(HttpStatus.OK).body(responses);
        }
        else {
            List<RoomResponse> responses = roomService.allRoomsActive();
            return ResponseEntity.status(HttpStatus.OK).body(responses);
        }
    }


    @GetMapping("rooms/find/{id}")
    public ResponseEntity<RoomResponse> findById(@PathVariable Long id)
    {
        RoomResponse response = roomService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("rooms/update/{id}")
    public ResponseEntity<RoomResponse> updateRoomDetails(@PathVariable Long id , @Valid @RequestBody RoomRequest roomRequest)
    {
        RoomResponse response = roomService.updateRoom(id,roomRequest);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping("rooms/deactivate/{id}")
    public ResponseEntity<RoomResponse> deactivateRoom(@PathVariable Long id)
    {
        RoomResponse response = roomService.deactivateRoom(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PatchMapping("rooms/activate/{id}")
    public ResponseEntity<RoomResponse> activateRoom(@PathVariable Long id)
    {
        RoomResponse response = roomService.activateRoom(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }



    @GetMapping("rooms/available")
    public ResponseEntity <List<RoomResponse>> availiableRooms(@RequestParam LocalDate checkIn , @RequestParam  LocalDate checkOut ,@RequestParam  Integer guests ,@RequestParam(required = false) RoomType roomType)
    {
        List<RoomResponse> response = roomService.findAllAvailiableRooms(checkIn,checkOut,guests,roomType);
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }



    }



