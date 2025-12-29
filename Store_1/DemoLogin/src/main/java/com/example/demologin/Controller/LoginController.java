package com.example.demologin.Controller;
import com.example.demologin.Dtos.LoginRequest;
import com.example.demologin.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class LoginController {

    private final UserService userService;
    public LoginController(UserService userService) {
        this.userService = userService;
    }

    /**
     * API đăng nhập
     */

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest loginRequest) {
        Map<String, Object> response = new HashMap<>();
        response.put("User findByUsername", userService.findByUsername(loginRequest.getUsername()));
        return ResponseEntity.ok(response);
    }
}