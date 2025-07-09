package it.cybsec.gestoreHotel.service;

import it.cybsec.gestoreHotel.model.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingService {

    Booking createBooking(Booking booking);
    Optional<Booking> getBookingById(Long id);
    List<Booking> getAllBookings();
    Booking updateBooking(Long id, Booking updatedBooking);
    void deleteBooking(Long id);
    List<Booking> getBookingsByUser(Long userId);
    List<Booking> getBookingsByHotel(Long hotelId);
    List<Booking> getTodayBookings();


}
