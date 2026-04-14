package com.product_search.product_search.prod.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "prod")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Prod {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productId;

    private String name;

    private String brand;

    private String productName;

    private String category;

    private LocalDateTime creatTime;

    public Prod(String productId, String name, String brand, String productName, String category, LocalDateTime createTime) {
        this.productId = productId;
        this.name = name;
        this.brand = brand;
        this.productName = productName;
        this.category = category;
        this.creatTime = createTime;
    }
}
