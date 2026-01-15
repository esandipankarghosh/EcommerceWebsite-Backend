package com.example.TestDemoApplication.DTO.Cart;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@NoArgsConstructor
public class CartDto {
    private String cartItemId;
    private String cartId;
    private String userId;
    private String productId;
    private Long quantity;
    private Long price;
}
