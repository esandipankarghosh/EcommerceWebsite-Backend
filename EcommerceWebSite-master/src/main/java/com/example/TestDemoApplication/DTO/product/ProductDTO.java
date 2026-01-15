package com.example.TestDemoApplication.DTO.product;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
    private String id;
    private String productName;
    private String category;
    private String subCategory;
    private String price;
    private String sellerName;
    private String sellerId;
    private String modelNumber;
    private String modelName;
    private String type;
    private String color;
    private String width;
    private String height;
    private String depth;
    private String rating;
    private String discount;
    private String quantity;
}
