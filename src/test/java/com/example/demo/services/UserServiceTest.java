package com.example.demo.services;

import com.example.demo.dto.request.UserRequestDto;
import com.example.demo.dto.response.UserResponseDto;
import com.example.demo.entity.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    void getAllUsersTest() {
        List<User> users = userService.getAllUsers();

        Assertions.assertNotNull(users);
        Assertions.assertNotEquals(0, users.size());

        for(User u : users){
            Assertions.assertNotNull(u.getId());
            Assertions.assertNotNull(u.getEmail());
        }
    }

    @Test
    void signUpUserTest() {
        UserRequestDto dto = new UserRequestDto();
        dto.setEmail("junittest" + System.currentTimeMillis() + "@mail.com");
        dto.setPassword("123456");
        dto.setRepeatPassword("123456");
        dto.setFullName("JUnit User");

        Boolean result = userService.signUp(dto);

        Assertions.assertTrue(result);
    }

    @Test
    void getMyProfileTest() {
        UserResponseDto profile = userService.getMyProfile();

        Assertions.assertNotNull(profile);
        Assertions.assertNotNull(profile.getId());
        Assertions.assertNotNull(profile.getEmail());
    }
    @Test
    void changePasswordTest() {

        Boolean result = userService.updatePassword(
                "123456",
                "newPassword123",
                "newPassword123"
        );

        Assertions.assertTrue(result);

        Boolean failed = userService.updatePassword(
                "wrongPassword",
                "anotherPass",
                "anotherPass"
        );

        Assertions.assertFalse(failed);
    }
}

