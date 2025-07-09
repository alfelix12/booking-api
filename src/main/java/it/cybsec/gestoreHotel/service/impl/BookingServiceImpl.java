package it.cybsec.gestoreHotel.service.impl;

import it.cybsec.gestoreHotel.model.Booking;
import it.cybsec.gestoreHotel.repository.BookingRepository;
import it.cybsec.gestoreHotel.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    @Override
    public Booking createBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    @Override
    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Override
    public Booking updateBooking(Long id, Booking updatedBooking) {
        return bookingRepository.findById(id).map(existingBooking -> {
            existingBooking.setCheckInDate(updatedBooking.getCheckInDate());
            existingBooking.setCheckOutDate(updatedBooking.getCheckOutDate());
            existingBooking.setNumberOfGuests(updatedBooking.getNumberOfGuests());
            existingBooking.setUser(updatedBooking.getUser());
            existingBooking.setRoom(updatedBooking.getRoom());
            return bookingRepository.save(existingBooking);
        }).orElseThrow(() -> new RuntimeException("Prenotazione non trovata con id: " + id));
    }

    @Override
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }

    @Override
    public List<Booking> getBookingsByUser(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    @Override
    public List<Booking> getBookingsByHotel(Long hotelId) {
        return bookingRepository.findByRoomHotelId(hotelId);
    }

    @Override
    public List<Booking> getTodayBookings() {
        LocalDate today = LocalDate.now();
        return bookingRepository.findByCheckInDate(today);
    }
}