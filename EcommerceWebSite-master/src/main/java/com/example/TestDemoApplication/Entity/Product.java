package com.example.TestDemoApplication.Entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Product")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    private String productId;

    private String productName;
    private String category;
    private String subCategory;
    private Long price;

    private String sellerId;
    private String sellerName;
    private String modelName;
    private String modelNumber;
    private String type;
    private String color;
    private Long width;
    private Long height;
    private Long depth;
    private Long rating;
    private Long discount;
    private Long quantity;

}
