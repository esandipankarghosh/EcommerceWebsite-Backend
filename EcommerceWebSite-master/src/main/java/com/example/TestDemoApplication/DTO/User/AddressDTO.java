package com.example.TestDemoApplication.DTO.User;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AddressDTO {
    @Id
    private String id;

    @ManyToOne
    @JoinColumn(name="userId")
    private String userId;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String pincode;
    private String addressType; // Home / Office / Other
    private boolean isDefault;


}
