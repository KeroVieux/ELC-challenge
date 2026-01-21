package com.elc.challenge.auth;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class AuthControllerTest {

    private final AuthController authController = new AuthController();

    @Test
    void loginReturnsTokenForValidCode() {
        Map<String, String> requestBody = Map.of("phone", "1234567890", "code", "123456");
        ResponseEntity<Map<String, String>> response = authController.login(requestBody);

        assertEquals(200, response.getStatusCode().value());
        Assertions.assertNotNull(response.getBody());
        assertEquals("MTIzNDU2Nzg5MA==", response.getBody().get("token"));
    }

    @Test
    void loginReturnsBadRequestForInvalidCode() {
        Map<String, String> requestBody = Map.of("phone", "1234567890", "code", "654321");
        ResponseEntity<Map<String, String>> response = authController.login(requestBody);

        assertEquals(400, response.getStatusCode().value());
        Assertions.assertNotNull(response.getBody());
        assertEquals("Invalid Phone or Code", response.getBody().get("message"));
    }

    @Test
    void loginReturnsBadRequestWhenCodeIsMissing() {
        Map<String, String> requestBody = Map.of("phone", "1234567890");
        ResponseEntity<Map<String, String>> response = authController.login(requestBody);

        assertEquals(400, response.getStatusCode().value());
        Assertions.assertNotNull(response.getBody());
        assertEquals("Invalid Phone or Code", response.getBody().get("message"));
    }

    @Test
    void loginReturnsBadRequestWhenPhoneIsMissing() {
        Map<String, String> requestBody = Map.of( "code", "123456");
        ResponseEntity<Map<String, String>> response = authController.login(requestBody);

        assertEquals(400, response.getStatusCode().value());
        Assertions.assertNotNull(response.getBody());
        assertEquals("Invalid Phone or Code", response.getBody().get("message"));
    }

    @Test
    void loginHandlesEmptyRequestBody() {
        Map<String, String> requestBody = Map.of();
        ResponseEntity<Map<String, String>> response = authController.login(requestBody);

        assertEquals(400, response.getStatusCode().value());
        Assertions.assertNotNull(response.getBody());
        assertEquals("Invalid Phone or Code", response.getBody().get("message"));
    }
}



