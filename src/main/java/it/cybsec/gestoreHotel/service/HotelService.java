package it.cybsec.gestoreHotel.service;


import it.cybsec.gestoreHotel.model.Hotel;

import java.util.List;
import java.util.Optional;

public interface HotelService {

    Hotel createHotel(Hotel hotel);
    Optional<Hotel> getHotelById(Long id);
    List<Hotel> getAllHotels();
    Hotel updateHotel(Long id, Hotel updatedHotel);
    void deleteHotel(Long id);
    List<Hotel> getHotelsByCity(String city);
    List<Hotel> getHotelsByManagerId(Long managerId);

}
