package com.phegon.PhegonAirline.services;

import com.phegon.PhegonAirline.dtos.BookingDTO;
import com.phegon.PhegonAirline.dtos.CreateBookingRequest;
import com.phegon.PhegonAirline.dtos.Response;
import com.phegon.PhegonAirline.enums.BookingStatus;

import java.util.List;

public interface  BookingService {

    Response<?> createBooking(CreateBookingRequest createBookingRequest);
    Response<BookingDTO> getBookingById(Long id);
    Response<List<BookingDTO>> getAllBookings();
    Response<List<BookingDTO>> getMyBookings();
    Response<?> updateBookingStatus(Long id, BookingStatus status);
}
