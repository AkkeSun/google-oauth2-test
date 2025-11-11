package com.example.googleoauth2test.controller;

import lombok.Data;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
class GetGoogleUserDataController {

    @PostMapping("/auth")
    public ResponseEntity<?> getUserInfo(
        @RequestHeader String googleAccessToken) {

        RestClient client = RestClient.create();
        GoogleUserInfo userInfo = client.get()
            .uri("https://www.googleapis.com/oauth2/v2/userinfo")
            .header(HttpHeaders.AUTHORIZATION, googleAccessToken)
            .retrieve()
            .body(GoogleUserInfo.class);

        /*
            todo: 실제 사용하는 경우 응답되는 정보를 기반으로 내부 DB 에 사용자 등록/로그인 처리를 합니다.
         */
        return ResponseEntity.ok(userInfo);
    }

    @Data
    static class GoogleUserInfo {
        private String id;
        private String email;
        private Boolean verified_email;
        private String name;
        private String given_name;
        private String family_name;
        private String picture;
        private String locale;
    }
}
