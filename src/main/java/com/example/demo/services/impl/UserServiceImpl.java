package com.example.demo.services.impl;

import com.example.demo.dto.request.UserRequestDto;
import com.example.demo.dto.response.UserResponseDto;
import com.example.demo.entity.Permission;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repositories.PermissionRepository;
import com.example.demo.repositories.UserRepository;
import com.example.demo.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PermissionRepository permissionRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    @Override
    public UserDetails loadUserByUsername(String s) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(s);
        if (user != null) return user;
        throw new UsernameNotFoundException("User not found");
    }

    @Override
    public Boolean signUp(UserRequestDto dto) {
        if (userRepository.findByEmail(dto.getEmail()) != null) return null;
        if (!dto.getPassword().equals(dto.getRepeatPassword())) return false;

        User user = userMapper.toEntity(dto);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        List<Permission> roles = new ArrayList<>();
        roles.add(permissionRepository.findByPermission("ROLE_USER"));
        user.setRoles(roles);

        userRepository.save(user);
        return true;
    }

    @Override
    public User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (!(auth instanceof AnonymousAuthenticationToken) && auth != null) {
            return (User) auth.getPrincipal();
        }
        return null;
    }

    @Override
    public UserResponseDto getMyProfile() {
        return userMapper.toDto(getCurrentUser());
    }
    @Override
    public void changeUserRole(Long id, String roleName) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Permission role = permissionRepository.findByPermission(roleName);
        if (role == null) throw new RuntimeException("Role not found");

        List<Permission> roles = new ArrayList<>();
        roles.add(role);
        user.setRoles(roles);

        userRepository.save(user);
    }
    @Override
    public Boolean updatePassword(String old, String curr, String repeat) {

        User user = getCurrentUser();
        if (user == null) return false;

        if (!passwordEncoder.matches(old, user.getPassword())) {
            return false;
        }

        if (!curr.equals(repeat)) {
            return false;
        }

        user.setPassword(passwordEncoder.encode(curr));
        userRepository.save(user);
        return true;
    }

    @Override
    public boolean blockUser(Long id) {
        User user = userRepository.findById(id).orElseThrow();
        user.setEnabled(false);
        userRepository.save(user);
        return true;
    }

    @Override
    public boolean unblockUser(Long id) {
        User user = userRepository.findById(id).orElseThrow();
        user.setEnabled(true);
        userRepository.save(user);
        return true;
    }
    @Override
    public UserResponseDto updateProfile(String fullName) {
        User user = getCurrentUser();
        user.setFullName(fullName);
        userRepository.save(user);
        return userMapper.toDto(user);
    }

    @Override public List<User> getAllUsers() { return userRepository.findAll(); }
    @Override public void deleteUser(Long id) { userRepository.deleteById(id); }
}