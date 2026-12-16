package com.hotelBooking.hotello.service;

import com.hotelBooking.hotello.dao.BookingRepository;
import com.hotelBooking.hotello.dao.CustomerRepository;
import com.hotelBooking.hotello.dao.RoomRepository;
import com.hotelBooking.hotello.dto.BookingRequest;
import com.hotelBooking.hotello.dto.BookingResponse;
import com.hotelBooking.hotello.entity.Booking;
import com.hotelBooking.hotello.entity.BookingStatus;
import com.hotelBooking.hotello.entity.Customer;
import com.hotelBooking.hotello.entity.Rooms;
import com.hotelBooking.hotello.exception.CustomerExceptionInactive;
import com.hotelBooking.hotello.exception.DataAlreadyExist;
import com.hotelBooking.hotello.exception.DataMustBeValid;
import com.hotelBooking.hotello.exception.DataNotFound;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService
{
    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final CustomerRepository customerRepository;
    private final EntityManager entityManager;

    @Transactional
    public BookingResponse createBooking(BookingRequest bookingRequest)
    {
        if(bookingRequest.getCheckIn()==null || bookingRequest.getCheckOut() ==null)
            throw new DataMustBeValid("checkin and chekout dates are mandatory!");

        if(bookingRequest.getCheckIn().isBefore(LocalDate.now()))
            throw new DataMustBeValid("chekun cannoto be in the pastt!!");

        if (!bookingRequest.getCheckOut().isAfter(bookingRequest.getCheckIn()))
            throw new DataMustBeValid("the chekin date cannot be after checkin!!");

        if (bookingRequest.getNumberOfGuests()==null || bookingRequest.getNumberOfGuests() <= 0)
            throw new DataMustBeValid("the no of guests should of required way");

        Customer customer = customerRepository.findById(bookingRequest.getCustomerId()).orElseThrow(() -> new DataNotFound("no customer with this requested id exist!!"));

        Rooms room = roomRepository.findByIdForUpdate(bookingRequest.getRoomId()).orElseThrow(() -> new DataNotFound("no room with this id exist!!"));

        if (!room.getActive())
            throw new CustomerExceptionInactive("The room you are requesting is not activr");

        if (bookingRequest.getNumberOfGuests() > room.getCapacity())
            throw new DataMustBeValid("the no of guests shuld be lower than the capaciy of the room");

        if (bookingRepository.existsConflictBooking(bookingRequest.getRoomId(), bookingRequest.getCheckIn(), bookingRequest.getCheckOut(), BookingStatus.CANCELLED))
            throw new DataAlreadyExist("rooms are already booked on these dates!!");


        Long noOfnights = findNoOfnights(bookingRequest.getCheckIn(), bookingRequest.getCheckOut());

        BigDecimal totalAmount = totalAmount(noOfnights,room.getPricePerNight());

        Booking book = new Booking();
        book.setCustomer(customer);
        book.setRoom(room);
        book.setNumberOfGuests(bookingRequest.getNumberOfGuests());
        book.setCheckIn(bookingRequest.getCheckIn());
        book.setCheckOut(bookingRequest.getCheckOut());
        book.setTotalAmount(totalAmount);
        book.setBookingStatus(BookingStatus.CONFIRMED);
        book.setBookingDate(LocalDateTime.now());

        Booking savedBooking = bookingRepository.save(book);

        return new BookingResponse(savedBooking);

    }


    private Long findNoOfnights(LocalDate checkin, LocalDate checkot) {
        Long nights = ChronoUnit.DAYS.between(checkin, checkot);
        return nights;
    }

    private BigDecimal totalAmount(Long noOfNights , BigDecimal pricepernight )
    {
        BigDecimal totalAmount=BigDecimal.valueOf(noOfNights).multiply(pricepernight);
        return totalAmount;
    }


    @Transactional(readOnly = true)
    public List<BookingResponse> getAllBookings()
    {
        List<Booking> bookings = bookingRepository.findAll();

        List<BookingResponse> responses = new ArrayList<>();

        for(Booking buk:bookings)
        {
            BookingResponse bp = new BookingResponse(buk);
            responses.add(bp);
        }
        return responses;
    }

    @Transactional(readOnly = true)
    public BookingResponse findBookingById(Long id)
    {
        Booking booking = bookingRepository.findById(id).orElseThrow(()->new DataNotFound("no booking with this id exist"));
        BookingResponse bookingResponse = new BookingResponse(booking);
        return bookingResponse;
    }


    public List<BookingResponse> findAllCustomerBookings(Long id)
    {
        if(!customerRepository.existsById(id))
            throw new DataNotFound("the customer with this id does not exist!!");

        List<Booking> booking = bookingRepository.findByCustomerId(id);
        List<BookingResponse> lbr = new ArrayList<>();

        for(Booking book:booking)
        {
            BookingResponse bookingResponse = new BookingResponse(book);
            lbr.add(bookingResponse);
        }
        return  lbr;

    }

    @Transactional
    public BookingResponse cancelBooking(Long id)
    {
        Booking booking = bookingRepository.findById(id).orElseThrow(()->new DataNotFound("the booking with this id does not exist"));

        Rooms rooms = roomRepository.findByIdForUpdate(booking.getRoom().getId()).orElseThrow(()->new DataNotFound("no room is assigned for this bookin"));

        entityManager.refresh(booking);


        if(booking.getBookingStatus().equals(BookingStatus.CANCELLED))
        {
            return new BookingResponse(booking);
        }

        if(booking.getBookingStatus()==(BookingStatus.COMPLETED))
            throw new DataAlreadyExist("this booking is already passed the checkout date!!");

        if(!(LocalDate.now().isBefore(booking.getCheckIn())))
            throw new DataAlreadyExist("You cannot cancel the booking now");



        booking.setBookingStatus(BookingStatus.CANCELLED);

        Booking saveBooking =bookingRepository.save(booking);

        return new BookingResponse(saveBooking);

    }

    @Transactional
    public BookingResponse stayOver(Long id)
    {
        Booking booking = bookingRepository.findById(id).orElseThrow(()->new DataNotFound("no booking with this id exist"));

        Rooms rooms = roomRepository.findByIdForUpdate(booking.getRoom().getId()).orElseThrow(()->new DataNotFound("Room Not Found!!"));

        entityManager.refresh(booking);

        if(booking.getBookingStatus()==BookingStatus.COMPLETED)
            return new BookingResponse(booking);

        if(booking.getBookingStatus()==BookingStatus.CANCELLED)
            throw new DataAlreadyExist("this booking is already cancelled you cant complete it anymore");

        if(LocalDate.now().isBefore(booking.getCheckOut()))
            throw new DataAlreadyExist("you can mark the booking as completed only after the checkout date!!");


        booking.setBookingStatus(BookingStatus.COMPLETED);
        Booking svbk = bookingRepository.save(booking);
        return new BookingResponse(svbk);

    }
}