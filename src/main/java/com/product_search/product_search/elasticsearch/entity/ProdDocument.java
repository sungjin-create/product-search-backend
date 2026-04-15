package com.product_search.product_search.elasticsearch.entity;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.elasticsearch.annotations.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(indexName = "prod")
public class ProdDocument {

    @Id
    private Long id;
    private String productId;
    private String name;
    private String brand;
    private String productName;
    private String category;
    private LocalDateTime createTime;

}