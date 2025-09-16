package net.temri.catalogueservice.config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.Map;

@Component
public class AuthService {
    @Autowired
    private RestTemplate restTemplate;

    public String   getAccessToken() {
        String tokenUrl = "http://localhost:8080/realms/openfeign-realm/protocol/openid-connect/token";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "password");
        body.add("client_id", "catalogue-client");
        body.add("client_secret", "your-client-secret");
        body.add("username", "user1");
        body.add("password", "1234");

        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);

        Map<String, Object> response = restTemplate.postForObject(tokenUrl, request, Map.class);
        System.out.println("Response: " +  response.get("access_token"));
        return response != null ? (String) response.get("access_token") : null;
    }
}