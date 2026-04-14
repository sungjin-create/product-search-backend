package com.product_search.product_search.prod.dto;

import com.product_search.product_search.prod.entity.Prod;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProdResponse{

    private Long id;
    private String productId;
    private String name;
    private String brand;
    private String productName;
    private String category;
    private LocalDateTime creatTime;
    private int totalProd;

    public ProdResponse(Prod prod, int totalProd) {
        this.id = prod.getId();
        this.productId = prod.getProductId();
        this.name = prod.getName();
        this.brand = prod.getBrand();
        this.productName = prod.getProductName();
        this.category = prod.getCategory();
        this.creatTime = prod.getCreatTime();
        this.totalProd = totalProd;
    }
}
