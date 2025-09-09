package it.cybsec.gestoreHotel.service.impl;

import it.cybsec.gestoreHotel.dto.RoomDTO;
import it.cybsec.gestoreHotel.model.Room;
import it.cybsec.gestoreHotel.repository.RoomRepository;
import it.cybsec.gestoreHotel.service.RoomService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;

    public RoomServiceImpl(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomDTO> getAllRooms() {
        return roomRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public RoomDTO getRoomById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Room not found: " + id));
        return toDTO(room);
    }

    @Override
    public RoomDTO createRoom(RoomDTO roomDTO) {
        Room toSave = toEntity(roomDTO);
        // L'ID non deve essere settato lato create
        toSave.setId(null);
        Room saved = roomRepository.save(toSave);
        return toDTO(saved);
    }

    @Override
    public RoomDTO updateRoom(Long id, RoomDTO roomDTO) {
        Room existing = roomRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Room not found: " + id));

        existing.setNumber(roomDTO.getNumber());
        existing.setType(roomDTO.getType());
        existing.setPrice(roomDTO.getPrice());

        Room updated = roomRepository.save(existing);
        return toDTO(updated);
    }

    @Override
    public void deleteRoom(Long id) {
        if (!roomRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Room not found: " + id);
        }
        roomRepository.deleteById(id);
    }

    // ---------- Mapping ----------
    private RoomDTO toDTO(Room room) {
        return new RoomDTO(room.getId(), room.getNumber(), room.getType(), room.getPrice());
    }

    private Room toEntity(RoomDTO dto) {
        return new Room(dto.getId(), dto.getNumber(), dto.getType(), dto.getPrice());
    }
}
