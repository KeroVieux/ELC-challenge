package com.elc.challenge.auth;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Base64;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
class AuthController {
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> body) {
        String phone = body.get("phone");
        String code = body.get("code");
        if (code == null || !code.equals("123456") || phone == null || phone.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Invalid Phone or Code"));
        }
        // Encoded the phone number as a simple token
        String token = Base64.getEncoder().encodeToString(phone.getBytes());
        return ResponseEntity.ok(Map.of("token", token));
    }
}
