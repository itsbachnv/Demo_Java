package com.example.demologin.Controller;

import com.example.demologin.Dtos.Filter;
import com.example.demologin.Dtos.LoginRequest;
import com.example.demologin.Dtos.UserResponseDTO;
import com.example.demologin.Entity.User;
import com.example.demologin.Service.UserService;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
