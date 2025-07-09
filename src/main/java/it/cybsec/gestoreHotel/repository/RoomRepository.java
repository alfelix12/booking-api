package it.cybsec.gestoreHotel.repository;

import it.cybsec.gestoreHotel.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByHotelId(Long hotelId);

    @Query("""
        SELECT r FROM Room r
        WHERE r.hotel.id = :hotelId
        AND (:minCapacity IS NULL OR r.capacity >= :minCapacity)
        AND (:roomType IS NULL OR r.roomType = :roomType)
        AND r.id NOT IN (
            SELECT b.room.id FROM Booking b
            WHERE b.checkInDate < :endDate AND b.checkOutDate > :startDate
        )
        """)
    List<Room> findAvailableRoomsByFilters(
            @Param("hotelId") Long hotelId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("minCapacity") Integer minCapacity,
            @Param("roomType") String roomType
    );

}