package it.cybsec.gestoreHotel.controller;
import it.cybsec.gestoreHotel.service.impl.AccessTokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AccessTokenController {

    private final AccessTokenService tokenService;

    public AccessTokenController(AccessTokenService tokenService) {
        this.tokenService = tokenService;
    }

    @PostMapping("/tokenadmin")
    public ResponseEntity<Map> getAdminToken() {
        return tokenService.getToken("alessandro_admin", "adminpw");
    }

    @PostMapping("/tokenmanager")
    public ResponseEntity<Map> getManagerToken() {
        return tokenService.getToken("mario_manager", "managerpw");
    }

    @PostMapping("/tokenuser")
    public ResponseEntity<Map> getUserToken() {
        return tokenService.getToken("luca_user", "userpw");
    }
}

