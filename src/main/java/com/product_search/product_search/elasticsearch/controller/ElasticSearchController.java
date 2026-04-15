package com.product_search.product_search.elasticsearch.controller;

import com.product_search.product_search.elasticsearch.service.ElasticSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/es")
public class ElasticSearchController {

    private final ElasticSearchService elasticSearchService;

    @PostMapping("/sync")
    public ResponseEntity syncFromDb() {
        elasticSearchService.syncFromDb();
        return ResponseEntity.ok("동기화 완료");
    }

    @GetMapping("/search")
    public ResponseEntity searchDBProducts(@RequestParam(required = false) String keyword) {
        elasticSearchService.search(keyword);
        return ResponseEntity.ok("success");
    }
}
