package it.cybsec.gestoreHotel.service.impl;

import it.cybsec.gestoreHotel.model.Hotel;
import it.cybsec.gestoreHotel.repository.HotelRepository;
import it.cybsec.gestoreHotel.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

    @Service
    @RequiredArgsConstructor
    public class HotelServiceImpl implements HotelService {

        private final HotelRepository hotelRepository;

        @Override
        public Hotel createHotel(Hotel hotel) {
            return hotelRepository.save(hotel);
        }

        @Override
        public Optional<Hotel> getHotelById(Long id) {
            return hotelRepository.findById(id);
        }

        @Override
        public List<Hotel> getAllHotels() {
            return hotelRepository.findAll();
        }

        @Override
        public Hotel updateHotel(Long id, Hotel updatedHotel) {
            return hotelRepository.findById(id).map(existingHotel -> {
                existingHotel.setHotelName(updatedHotel.getHotelName());
                existingHotel.setHotelDescription(updatedHotel.getHotelDescription());
                existingHotel.setHotelAddress(updatedHotel.getHotelAddress());
                existingHotel.setHotelCity(updatedHotel.getHotelCity());
                existingHotel.setHotelPhoneNumber(updatedHotel.getHotelPhoneNumber());
                existingHotel.setHotelEmail(updatedHotel.getHotelEmail());
                existingHotel.setManager(updatedHotel.getManager());
                return hotelRepository.save(existingHotel);
            }).orElseThrow(() -> new RuntimeException("Hotel non trovato con id: " + id));
        }

        @Override
        public void deleteHotel(Long id) {
            hotelRepository.deleteById(id);
        }

        @Override
        public List<Hotel> getHotelsByCity(String city) {
            return hotelRepository.findByHotelCityIgnoreCase(city);
        }

        @Override
        public List<Hotel> getHotelsByManagerId(Long managerId) {
            return hotelRepository.findByManagerId(managerId);
        }
}
