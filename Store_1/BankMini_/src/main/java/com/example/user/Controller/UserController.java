package com.example.user.Controller;

import com.example.user.Dtos.UserResponseDTO;
import com.example.user.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {
    public final UserService _userService;

    public UserController(UserService userService) {
        _userService = userService;
    }

    @GetMapping("filter")
    public ResponseEntity<List<UserResponseDTO>> login(@RequestParam(required = false) String username,
                                                       @RequestParam(required = false) String email,
                                                       @RequestParam(required = false) String status) {
        List<UserResponseDTO> userListFilter = _userService.filter(username, email, status);
        return ResponseEntity.ok(userListFilter);
    }

}
