package com.example.googleoauth2test.controller;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
class HandleGoogleOauth2Controller {

    @Value("${ouath2.client-id}")
    private String clientId;

    @Value("${ouath2.client-secret}")
    private String clientSecret;

    /*
        https://accounts.google.com/o/oauth2/v2/auth?client_id=클라이언트아이디&redirect_uri=http://localhost:8080/auth/google&response_type=code&scope=email%20profile%20openid&access_type=offline&prompt=consent
     */
    @GetMapping("/auth/google")
    public ResponseEntity<?> handleGoogleCallback(
        @RequestParam("code") String code) {

        RestClient client = RestClient.create();
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("code", code);
        formData.add("client_id", clientId);
        formData.add("client_secret", clientSecret);
        formData.add("redirect_uri", "http://localhost:8080/auth/google");
        formData.add("grant_type", "authorization_code");

        return ResponseEntity.ok(client.post()
            .uri("https://oauth2.googleapis.com/token")
            .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_FORM_URLENCODED_VALUE)
            .body(formData)
            .retrieve()
            .body(GoogleTokenResponse.class));
    }

    @Data
    static class GoogleTokenResponse {

        private String access_token;
        private String id_token;
        private String scope;
        private String token_type;
        private Long expires_in;
    }
}