package com.example.Ecommerce.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String desc;
    private String brand;
    private String category;
    private BigDecimal price;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date releaseDate;
    private int stockQuantity;
    private int available;

    private String imageName;
    private String imageType;

    @Lob
    private byte[] imageData;

}
