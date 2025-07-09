package it.cybsec.gestoreHotel.repository;

import it.cybsec.gestoreHotel.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserId(Long userId);
    List<Booking> findByRoomHotelId(Long hotelId); // annidato: Room -> Hotel
    List<Booking> findByCheckInDate(LocalDate date);

}