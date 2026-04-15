package com.product_search.product_search.prod.controller;

import com.product_search.product_search.prod.service.DbProdSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/db")
public class ProdController {

    private final DbProdSearchService dbProdSearchService;

    @GetMapping("/search")
    public ResponseEntity searchDBProducts(@RequestParam(required = false) String keyword) {
        dbProdSearchService.search(keyword);
        return ResponseEntity.ok("success");
    }

    @PostMapping("/dummy")
    public ResponseEntity saveDummyProd(@RequestParam int count){
        dbProdSearchService.saveDummyProd(count);
        return ResponseEntity.ok("success");
    }

}
