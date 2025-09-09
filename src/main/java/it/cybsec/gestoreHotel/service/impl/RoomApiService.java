package it.cybsec.gestoreHotel.service.impl;

import it.cybsec.gestoreHotel.config.KeycloakTokenManager;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RoomApiService {

    private final RestTemplate restTemplate;
    private final KeycloakTokenManager tokenManager;

    @Value("${rooms.api.url}") // es. http://localhost:8080/api/rooms
    private String roomsApiUrl;

    public RoomApiService(RestTemplate restTemplate, KeycloakTokenManager tokenManager) {
        this.restTemplate = restTemplate;
        this.tokenManager = tokenManager;
    }

    // GET
    public ResponseEntity<String> getRooms(String username, String password) {
        HttpHeaders headers = createAuthHeaders(username, password);
        HttpEntity<Void> entity = new HttpEntity<>(headers);
        return restTemplate.exchange(roomsApiUrl, HttpMethod.GET, entity, String.class);
    }

    // POST
    public ResponseEntity<String> createRoom(String username, String password, String roomJson) {
        HttpHeaders headers = createAuthHeaders(username, password);
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(roomJson, headers);
        return restTemplate.exchange(roomsApiUrl, HttpMethod.POST, entity, String.class);
    }

    // PUT
    public ResponseEntity<String> updateRoom(String username, String password, Long id, String roomJson) {
        HttpHeaders headers = createAuthHeaders(username, password);
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(roomJson, headers);
        return restTemplate.exchange(roomsApiUrl + "/" + id, HttpMethod.PUT, entity, String.class);
    }

    // DELETE
    public ResponseEntity<String> deleteRoom(String username, String password, Long id) {
        HttpHeaders headers = createAuthHeaders(username, password);
        HttpEntity<Void> entity = new HttpEntity<>(headers);
        return restTemplate.exchange(roomsApiUrl + "/" + id, HttpMethod.DELETE, entity, String.class);
    }

    // Metodo helper per creare gli header con token
    private HttpHeaders createAuthHeaders(String username, String password) {
        String token = tokenManager.getAccessToken(username, password);
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        return headers;
    }
}