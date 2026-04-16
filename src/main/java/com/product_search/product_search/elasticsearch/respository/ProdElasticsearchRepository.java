package com.product_search.product_search.elasticsearch.respository;

import com.product_search.product_search.elasticsearch.entity.ProdDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;

public interface ProdElasticsearchRepository extends ElasticsearchRepository<ProdDocument, Long> {
    List<ProdDocument> findByNameContainingOrProductNameContainingOrBrandContainingOrCategoryContaining(
            String nameKeyword,
            String productNameKeyword,
            String brandKeyword,
            String categoryKeyword
    );
}
