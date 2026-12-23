package com.ensa.scrum.controller;

import com.ensa.scrum.dto.user.ResponseUserDto;
import com.ensa.scrum.exception.ResourceNotFoundException;
import com.ensa.scrum.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;

    @GetMapping
    public ResponseEntity<List<ResponseUserDto>> findAll() {
        List<ResponseUserDto> users = userRepository.findAll()
                .stream()
                .map(user -> new ResponseUserDto(user.getId(), user.getName(), user.getEmail()))
                .toList();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ResponseUserDto> get(@PathVariable Long userId) {
        ResponseUserDto user = userRepository.findById(userId)
                .map(entity -> new ResponseUserDto(entity.getId(), entity.getName(), entity.getEmail()))
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return ResponseEntity.ok(user);
    }
}
