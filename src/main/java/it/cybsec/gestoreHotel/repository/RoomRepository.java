package it.cybsec.gestoreHotel.repository;

import it.cybsec.gestoreHotel.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
