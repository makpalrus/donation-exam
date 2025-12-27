package com.example.demo.controllers;

import com.example.demo.dto.request.PasswordChangeDto;
import com.example.demo.dto.request.UserRequestDto;
import com.example.demo.dto.response.UserResponseDto;
import com.example.demo.mapper.UserMapper;
import com.example.demo.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(@RequestBody UserRequestDto request) {
        Boolean result = userService.signUp(request);
        if (result != null && result) {
            return new ResponseEntity<>(HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    @GetMapping("/login")
    public ResponseEntity<UserResponseDto> login(Authentication authentication) {

        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        return ResponseEntity.ok(userService.getMyProfile());
    }

    @PostMapping("/change-password")
    public ResponseEntity<String> changePassword(@RequestBody PasswordChangeDto request) {
        Boolean result = userService.updatePassword(
                request.getOldPassword(),
                request.getNewPassword(),
                request.getRepeatNewPassword()
        );
        if (result != null && result) {
            return ResponseEntity.ok("Password updated");
        }
        return ResponseEntity.badRequest().body("Error updating password");
    }

    @GetMapping("/profile")
    public ResponseEntity<UserResponseDto> getProfile() {
        return ResponseEntity.ok(userService.getMyProfile());
    }

    @PutMapping("/profile")
    public ResponseEntity<UserResponseDto> updateProfile(
            @RequestParam String fullName
    ){
        return ResponseEntity.ok(userService.updateProfile(fullName));
    }

}

