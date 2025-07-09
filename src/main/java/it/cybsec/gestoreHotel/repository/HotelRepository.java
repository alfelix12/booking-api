package it.cybsec.gestoreHotel.repository;

import it.cybsec.gestoreHotel.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {

    List<Hotel> findByHotelCityIgnoreCase(String city);
    List<Hotel> findByManagerId(Long managerId);

}