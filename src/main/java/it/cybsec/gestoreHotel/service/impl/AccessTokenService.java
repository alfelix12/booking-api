package it.cybsec.gestoreHotel.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class AccessTokenService {

        private final RestTemplate restTemplate;

        @Value("${keycloak.auth-server-url}")
        private String keycloakUrl;

        @Value("${keycloak.realm}")
        private String realm;

        @Value("${keycloak.resource}")
        private String clientId;

        public AccessTokenService(RestTemplate restTemplate) {
            this.restTemplate = restTemplate;
        }

        public ResponseEntity<Map> getToken(String username, String password) {
            String url = keycloakUrl + "/realms/" + realm + "/protocol/openid-connect/token";

            MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
            params.add("grant_type", "password");
            params.add("client_id", clientId);
            params.add("username", username);
            params.add("password", password);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(params, headers);

            return restTemplate.postForEntity(url, request, Map.class);
        }
    }


