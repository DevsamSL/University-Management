package com.bootcamp.login;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("api/v1/login")
public class LoginController {

    @GetMapping("")
    public ResponseEntity<?> login(Authentication auth) {
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String role = auth.getAuthorities().stream()
                .findFirst()
                .get()
                .getAuthority()
                .replace("ROLE_", "");
        Map<String, String> answer = new HashMap<>();
        answer.put("user", auth.getName());
        answer.put("role", role);
        return ResponseEntity.ok(answer);
    }
}
