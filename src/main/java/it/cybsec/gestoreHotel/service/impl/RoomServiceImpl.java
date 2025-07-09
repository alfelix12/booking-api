package it.cybsec.gestoreHotel.service.impl;

import it.cybsec.gestoreHotel.model.Room;
import it.cybsec.gestoreHotel.repository.RoomRepository;
import it.cybsec.gestoreHotel.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;

    @Override
    public Room createRoom(Room room) {
        return roomRepository.save(room);
    }

    @Override
    public Optional<Room> getRoomById(Long id) {
        return roomRepository.findById(id);
    }

    @Override
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    @Override
    public Room updateRoom(Long id, Room updatedRoom) {
        return roomRepository.findById(id).map(existingRoom -> {
            existingRoom.setRoomNumber(updatedRoom.getRoomNumber());
            existingRoom.setRoomType(updatedRoom.getRoomType());
            existingRoom.setRoomPricePerNight(updatedRoom.getRoomPricePerNight());
            existingRoom.setRoomCapacity(updatedRoom.getRoomCapacity());
            existingRoom.setRoomIsAvailable(updatedRoom.isRoomIsAvailable());
            return roomRepository.save(existingRoom);
        }).orElseThrow(() -> new RuntimeException("Camera non trovata con id: " + id));
    }

    @Override
    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }

    @Override
    public List<Room> getRoomsByHotel(Long hotelId) {
        return roomRepository.findByHotelId(hotelId);
    }

    @Override
    public List<Room> findAvailableRoomsByFilters(Long hotelId, LocalDate startDate, LocalDate endDate, Integer minCapacity, String roomType) {
        return roomRepository.findAvailableRoomsByFilters(hotelId, startDate, endDate, minCapacity, roomType);
    }
}