package it.cybsec.gestoreHotel.config;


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
import java.util.concurrent.ConcurrentHashMap;

@Service
public class KeycloakTokenManager {

    private final RestTemplate restTemplate = new RestTemplate();
    private final Map<String, UserToken> tokenCache = new ConcurrentHashMap<>();

    @Value("${keycloak.auth-server-url}")
    private String keycloakUrl;

    @Value("${keycloak.realm}")
    private String realm;

    @Value("${keycloak.resource}")
    private String clientId;

    public synchronized String getAccessToken(String username, String password) {
        UserToken userToken = tokenCache.get(username);

        if (userToken == null || userToken.isExpired()) {
            userToken = refreshOrLogin(username, password, userToken);
            tokenCache.put(username, userToken);
        }
        return userToken.getAccessToken();
    }

    private UserToken refreshOrLogin(String username, String password, UserToken existingToken) {
        if (existingToken != null && existingToken.getRefreshToken() != null) {
            try {
                return refreshToken(existingToken.getRefreshToken(), username);
            } catch (Exception e) {
            }
        }
        return login(username, password);
    }

    private UserToken login(String username, String password) {
        String url = keycloakUrl + "/realms/" + realm + "/protocol/openid-connect/token";

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("grant_type", "password");
        params.add("client_id", clientId);
        params.add("username", username);
        params.add("password", password);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        ResponseEntity<Map> resp = restTemplate.postForEntity(url, new HttpEntity<>(params, headers), Map.class);
        return createUserToken(resp.getBody(), username);
    }

    private UserToken refreshToken(String refreshToken, String username) {
        String url = keycloakUrl + "/realms/" + realm + "/protocol/openid-connect/token";

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("grant_type", "refresh_token");
        params.add("client_id", clientId);
        params.add("refresh_token", refreshToken);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        ResponseEntity<Map> resp = restTemplate.postForEntity(url, new HttpEntity<>(params, headers), Map.class);
        return createUserToken(resp.getBody(), username);
    }

    private UserToken createUserToken(Map body, String username) {
        String accessToken = (String) body.get("access_token");
        String refreshToken = (String) body.get("refresh_token");
        int expiresIn = (int) body.get("expires_in");

        long expiresAt = System.currentTimeMillis() + (expiresIn - 30) * 1000L;
        return new UserToken(accessToken, refreshToken, expiresAt);
    }

    private static class UserToken {
        private final String accessToken;
        private final String refreshToken;
        private final long expiresAt;

        public UserToken(String accessToken, String refreshToken, long expiresAt) {
            this.accessToken = accessToken;
            this.refreshToken = refreshToken;
            this.expiresAt = expiresAt;
        }

        public boolean isExpired() {
            return System.currentTimeMillis() > expiresAt;
        }

        public String getAccessToken() {
            return accessToken;
        }

        public String getRefreshToken() {
            return refreshToken;
        }
    }
}
