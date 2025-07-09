package it.cybsec.gestoreHotel.service;

import it.cybsec.gestoreHotel.model.Room;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RoomService {

    Room createRoom(Room room);
    Optional<Room> getRoomById(Long id);
    List<Room> getAllRooms();
    Room updateRoom(Long id, Room updatedRoom);
    void deleteRoom(Long id);
    List<Room> getRoomsByHotel(Long hotelId);
    List<Room> findAvailableRoomsByFilters(Long hotelId, LocalDate startDate, LocalDate endDate, Integer minCapacity, String roomType);

}
