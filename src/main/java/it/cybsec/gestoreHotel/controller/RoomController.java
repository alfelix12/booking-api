package it.cybsec.gestoreHotel.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import it.cybsec.gestoreHotel.dto.RoomDTO;
import it.cybsec.gestoreHotel.service.RoomService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Tag(name = "Room", description = "Gestione delle camere (CRUD)")
@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @Operation(summary = "Recupera tutte le camere",
            description = "Restituisce la lista completa delle camere presenti nel sistema. Accessibile a ADMIN, MANAGER e USER.")
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','USER')")
    public List<RoomDTO> getAllRooms() {
        return roomService.getAllRooms();
    }

    @Operation(summary = "Recupera una camera per ID",
            description = "Restituisce i dettagli di una singola camera dato il suo ID. Accessibile a ADMIN, MANAGER e USER.")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','USER')")
    public RoomDTO getRoomById(@PathVariable @Min(1) Long id) {
        return roomService.getRoomById(id);
    }

    @Operation(summary = "Crea una nuova camera",
            description = "Permette la creazione di una nuova camera. Accessibile a ADMIN e MANAGER.")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public RoomDTO createRoom(@Valid @RequestBody RoomDTO roomDTO) {
        return roomService.createRoom(roomDTO);
    }

    @Operation(summary = "Aggiorna una camera esistente",
            description = "Aggiorna i dettagli di una camera esistente dato il suo ID. Accessibile a ADMIN e MANAGER.")
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public RoomDTO updateRoom(@PathVariable @Min(1) Long id,
                              @Valid @RequestBody RoomDTO roomDTO) {
        return roomService.updateRoom(id, roomDTO);
    }

    @Operation(summary = "Elimina una camera",
            description = "Elimina una camera esistente dal sistema dato il suo ID. Accessibile solo a ADMIN.")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteRoom(@PathVariable @Min(1) Long id) {
        roomService.deleteRoom(id);
    }
}
