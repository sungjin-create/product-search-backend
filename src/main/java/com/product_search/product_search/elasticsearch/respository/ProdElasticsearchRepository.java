package com.product_search.product_search.elasticsearch.respository;

import com.product_search.product_search.elasticsearch.entity.ProdDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface ProdElasticsearchRepository extends ElasticsearchRepository<ProdDocument, Long> {
}
