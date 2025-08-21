package ru.s4toshh1.springsecuritystart;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.Map;

@RestController
public class GreeetingsRestController {

    @GetMapping("/api/v1/greetings")
    public ResponseEntity<Map<String, String>> greetings() {
         UserDetails principal = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok()
                .body(Map.of("greeting", "Hello, " + principal.getUsername()));
    }

    @GetMapping("/api/v2/greetings")
    public ResponseEntity<Map<String, String>> greetingsV2(HttpServletRequest request) {
        UserDetails principal = (UserDetails) ((Authentication) request.getUserPrincipal()).getPrincipal();
        return ResponseEntity.ok()
                .body(Map.of("greeting", "Hello, " + principal.getUsername()));
    }

    @GetMapping("/api/v3/greetings")
    public ResponseEntity<Map<String, String>> greetingsV3(@AuthenticationPrincipal UserDetails principal) {
        return ResponseEntity.ok()
                .body(Map.of("greeting", "Hello, " + principal.getUsername() + " V3"));
    }

}
