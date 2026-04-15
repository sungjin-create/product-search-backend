package com.product_search.product_search.elasticsearch.respository;

import com.product_search.product_search.elasticsearch.entity.ProdDocument;
import org.springframework.data.elasticsearch.annotations.Query;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;

public interface ProdElasticsearchRepository extends ElasticsearchRepository<ProdDocument, Long> {

    @Query("""
        {
          "multi_match": {
            "query": "?0",
            "fields": ["name", "brand", "productName", "category"]
          }
        }
        """)
    List<ProdDocument> findByKeyword(String keyword);
}
