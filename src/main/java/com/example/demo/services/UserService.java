package com.example.demo.services;
import com.example.demo.dto.request.UserRequestDto;
import com.example.demo.dto.response.UserResponseDto;
import com.example.demo.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import java.util.List;

public interface UserService extends UserDetailsService {
    Boolean signUp(UserRequestDto dto);
    Boolean updatePassword(String old, String curr, String repeat);
    UserResponseDto getMyProfile();
    User getCurrentUser();
    List<User> getAllUsers();
    void changeUserRole(Long id, String role);
    void deleteUser(Long id);

    boolean blockUser(Long id);

    boolean unblockUser(Long id);

    UserResponseDto updateProfile(String fullName);
}