package it.cybsec.gestoreHotel.controller;

import it.cybsec.gestoreHotel.service.impl.RoomApiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
public class RoomApiTestController {

    private final RoomApiService roomApiService;

    public RoomApiTestController(RoomApiService roomApiService) {
        this.roomApiService = roomApiService;
    }

    // ---------- ADMIN ----------
    @GetMapping("/rooms-admin")
    public ResponseEntity<String> getRoomsAsAdmin() {
        return roomApiService.getRooms("alessandro_admin", "adminpw");
    }

    @PostMapping("/rooms-admin")
    public ResponseEntity<String> createRoomAsAdmin(@RequestBody String roomJson) {
        return roomApiService.createRoom("alessandro_admin", "adminpw", roomJson);
    }

    @PutMapping("/rooms-admin/{id}")
    public ResponseEntity<String> updateRoomAsAdmin(@PathVariable Long id, @RequestBody String roomJson) {
        return roomApiService.updateRoom("alessandro_admin", "adminpw", id, roomJson);
    }

    @DeleteMapping("/rooms-admin/{id}")
    public ResponseEntity<String> deleteRoomAsAdmin(@PathVariable Long id) {
        return roomApiService.deleteRoom("alessandro_admin", "adminpw", id);
    }

    // ---------- MANAGER ----------
    @GetMapping("/rooms-manager")
    public ResponseEntity<String> getRoomsAsManager() {
        return roomApiService.getRooms("mario_manager", "managerpw");
    }

    @PostMapping("/rooms-manager")
    public ResponseEntity<String> createRoomAsManager(@RequestBody String roomJson) {
        return roomApiService.createRoom("mario_manager", "managerpw", roomJson);
    }

    @PutMapping("/rooms-manager/{id}")
    public ResponseEntity<String> updateRoomAsManager(@PathVariable Long id, @RequestBody String roomJson) {
        return roomApiService.updateRoom("mario_manager", "managerpw", id, roomJson);
    }

    @DeleteMapping("/rooms-manager/{id}")
    public ResponseEntity<String> deleteRoomAsManager(@PathVariable Long id) {
        return roomApiService.deleteRoom("mario_manager", "managerpw", id);
    }

    // ---------- USER ----------
    @GetMapping("/rooms-user")
    public ResponseEntity<String> getRoomsAsUser() {
        return roomApiService.getRooms("luca_user", "userpw");
    }


}
