package com.example.TestDemoApplication.DTO.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterDTO {
    private String userId;
    private String userName;
    private String password;
    private String role;
    private String email;
    private String cartId;
}
