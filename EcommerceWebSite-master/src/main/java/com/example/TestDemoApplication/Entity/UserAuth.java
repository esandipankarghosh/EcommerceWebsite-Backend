package com.example.TestDemoApplication.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "admin")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserAuth {
    @Id
    private String userId;
    private String userName;
    private String password;
    private String role;
    private String email;
    private String cartId;


}
