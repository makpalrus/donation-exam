package com.example.demo.dto.request;
import lombok.Data;

@Data
public class PasswordChangeDto {
    private String oldPassword;
    private String newPassword;
    private String repeatNewPassword;
}
