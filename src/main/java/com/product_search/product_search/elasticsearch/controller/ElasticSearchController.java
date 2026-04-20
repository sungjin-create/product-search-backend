package com.product_search.product_search.elasticsearch.controller;

import com.product_search.product_search.elasticsearch.service.ElasticSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.IndexOperations;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.product_search.product_search.elasticsearch.entity.ProdDocument;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/es")
public class ElasticSearchController {

    private final ElasticSearchService elasticSearchService;
    private final ElasticsearchOperations elasticsearchOperations;

    @GetMapping("/search")
    public ResponseEntity searchDBProducts(@RequestParam String keyword) {
        elasticSearchService.search(keyword);
        return ResponseEntity.ok("success");
    }

    @PostMapping("/sync")
    public ResponseEntity syncFromDb() {
        elasticSearchService.syncFromDb();
        return ResponseEntity.ok("동기화 완료");
    }

}
