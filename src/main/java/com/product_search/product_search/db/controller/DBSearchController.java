package com.product_search.product_search.db.controller;

import com.product_search.product_search.db.service.DBSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController("/api/db")
@RequiredArgsConstructor
public class DBSearchController {
    private final DBSearchService dbSearchService;

    @GetMapping("/search")
    public ResponseEntity searchDBProducts(@RequestParam(required = false) String keyword) {
        dbSearchService.search(dbSearchService::findByKeyword, keyword);
        return ResponseEntity.ok("success");
    }
}
