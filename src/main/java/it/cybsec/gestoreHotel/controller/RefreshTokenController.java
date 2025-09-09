package it.cybsec.gestoreHotel.controller;

import it.cybsec.gestoreHotel.service.impl.RefreshTokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class RefreshTokenController {

    private final RefreshTokenService keycloakAuthService;

    public RefreshTokenController(RefreshTokenService keycloakAuthService) {
        this.keycloakAuthService = keycloakAuthService;
    }

    @PostMapping("/refresh")
    public ResponseEntity<Map<String, Object>> refreshToken(@RequestParam String refreshToken) {
        Map<String, Object> tokens = keycloakAuthService.refreshToken(refreshToken);
        return ResponseEntity.ok(tokens);
    }
}