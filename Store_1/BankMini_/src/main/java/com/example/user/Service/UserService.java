package com.example.user.Service;

import com.example.user.Dtos.UserResponseDTO;
import com.example.user.Entity.User;
import com.example.user.Entity.UserSpecification;
import com.example.user.Entity.UserStatus;
import com.example.user.Repository.UserRepository;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository _userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this._userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User findByUsername(String username) {
        return _userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found!"));
    }

    public List<UserResponseDTO> filter(String username, String email, String status) {
        Specification<User> spec = UserSpecification.filter(username, email, status);
        return _userRepository.findAll(spec).stream().map(u -> {
            UserResponseDTO dtos = new UserResponseDTO();
            dtos.setUsername(u.getUsername());
            dtos.setUserId(u.getUserId());
            dtos.setEmail(u.getEmail());
            dtos.setStatus(String.valueOf(u.getStatus()));
            return dtos;
        }).toList();
    }

    public void register(String rawPassword) {
        String hash = passwordEncoder.encode(rawPassword);
        User user = new User();
        user.setUsername();

    }

}
