package com.example.TestDemoApplication.DTO.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResetPasswordDto {
    private String userId;
    private String email;
    private String oldPassword;
    private String newPassword;
    private String newCnfPassword;
    }