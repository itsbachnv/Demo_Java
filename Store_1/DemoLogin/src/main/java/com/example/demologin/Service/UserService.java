package com.example.demologin.Service;

import com.example.demologin.Dtos.UserResponseDTO;
import com.example.demologin.Entity.User;
import com.example.demologin.Entity.UserSpecification;
import com.example.demologin.Entity.UserStatus;
import com.example.demologin.Repository.UserRepository;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository _userRepository;
    public UserService(UserRepository userRepository){
        this._userRepository = userRepository;
    }

    public User findActiveUserForLogin(String login) {
        User user = _userRepository.findActiveUserForLogin(login.trim())
                .orElseThrow(() -> new RuntimeException("User not found or not active"));
        if (user.getStatus() != UserStatus.ACTIVE) throw  new RuntimeException("User not active");
        return user;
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
}
