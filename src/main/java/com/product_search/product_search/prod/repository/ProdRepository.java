package com.product_search.product_search.prod.repository;

import com.product_search.product_search.prod.entity.Prod;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProdRepository extends JpaRepository<Prod, Long> {

    @Query("select count(p) from Prod p")
    int countAllProd();

    @Query("""
        select p
        from Prod p
        where lower(p.name) like :keywordPattern
            or lower(p.brand) like :keywordPattern
            or lower(p.productName) like :keywordPattern
            or lower(p.category) like :keywordPattern
    """)

    Page<Prod> search(@Param("keywordPattern") String keywordPattern, Pageable pageable);



}
