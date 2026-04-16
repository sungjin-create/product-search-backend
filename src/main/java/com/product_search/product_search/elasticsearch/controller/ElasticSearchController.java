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

    @PostMapping("/sync")
    public ResponseEntity syncFromDb() {
        IndexOperations indexOps = elasticsearchOperations.indexOps(ProdDocument.class);
        if (indexOps.exists()) {
            indexOps.delete();
        }
        indexOps.createWithMapping();
        elasticSearchService.syncFromDb();
        return ResponseEntity.ok("동기화 완료");
    }

    @DeleteMapping("/index")
    public ResponseEntity deleteIndex() {
        IndexOperations indexOps = elasticsearchOperations.indexOps(ProdDocument.class);
        if (indexOps.exists()) {
            indexOps.delete();
            indexOps.createWithMapping();
            return ResponseEntity.ok("인덱스 삭제 및 재생성 완료");
        }
        return ResponseEntity.ok("인덱스가 존재하지 않음");
    }

    @GetMapping("/search")
    public ResponseEntity searchDBProducts(@RequestParam String keyword) {
        elasticSearchService.search(keyword);
        return ResponseEntity.ok("success");
    }
}
