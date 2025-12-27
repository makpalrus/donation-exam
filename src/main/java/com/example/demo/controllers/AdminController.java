package com.example.demo.controllers;

import com.example.demo.dto.response.UserResponseDto;
import com.example.demo.mapper.UserMapper;
import com.example.demo.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class AdminController {

    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping("/users")
    public List<UserResponseDto> getAllUsers() {
        return userMapper.toDtoList(userService.getAllUsers());
    }

    @PostMapping("/assign-role/{id}")
    public void assignRole(@PathVariable Long id, @RequestParam String role) {
        userService.changeUserRole(id, role);
    }
    @PutMapping("/change-role/{userId}")
    public ResponseEntity<String> changeRole(@PathVariable Long userId,
                                             @RequestParam String role) {
        userService.changeUserRole(userId, role);
        return ResponseEntity.ok("Role updated to " + role);
    }

    @PostMapping("/block/{id}")
    public ResponseEntity<String> blockUser(@PathVariable Long id) {

        boolean result = userService.blockUser(id);
        if (result) {
            return ResponseEntity.ok("User blocked");
        }

        return ResponseEntity.badRequest().body("User not found");
    }

    @PostMapping("/unblock/{id}")
    public ResponseEntity<String> unblockUser(@PathVariable Long id) {

        boolean result = userService.unblockUser(id);
        if (result) {
            return ResponseEntity.ok("User unblocked");
        }

        return ResponseEntity.badRequest().body("User not found");
    }
}