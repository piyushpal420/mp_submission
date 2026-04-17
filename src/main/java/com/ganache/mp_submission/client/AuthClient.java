package com.ganache.mp_submission.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class AuthClient {

    private final RestTemplate restTemplate;

    @Value("${auth.base-url}")
    private String authBaseUrl;

    public AuthClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Long validate(String authHeader) {

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", authHeader);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<Map> response = restTemplate.exchange(
                    authBaseUrl + "/validate",
                    HttpMethod.GET,
                    entity,
                    Map.class
            );

            Map body = response.getBody();
            return Long.valueOf(body.get("id").toString());

        } catch (HttpClientErrorException.Unauthorized e) {
            throw new RuntimeException("Unauthorized");
        } catch (Exception e) {
            throw new RuntimeException("Auth service unavailable");
        }
    }
}