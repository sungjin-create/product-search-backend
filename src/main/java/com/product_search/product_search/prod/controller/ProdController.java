package com.product_search.product_search.prod.controller;

import com.product_search.product_search.common.response.ApiResponse;
import com.product_search.product_search.common.response.PageResponse;
import com.product_search.product_search.config.SearchProperties;
import com.product_search.product_search.prod.dto.ProdRequest;
import com.product_search.product_search.prod.dto.ProdResponse;
import com.product_search.product_search.prod.dto.ProdSearchCriteria;
import com.product_search.product_search.prod.search.ProdSearchEngine;
import com.product_search.product_search.prod.search.ProdSearchFacade;
import com.product_search.product_search.prod.service.ProdService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/prod")
public class ProdController {

    private final ProdService prodService;
    private final ProdSearchFacade prodSearchFacade;
    private final SearchProperties searchProperties;

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<PageResponse<ProdResponse>>> searchProducts(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String engine,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        ProdSearchEngine selectedEngine = engine != null
                ? ProdSearchEngine.from(engine)
                : searchProperties.defaultEngine();
        PageResponse<ProdResponse> products = prodSearchFacade.search(
                selectedEngine,
                new ProdSearchCriteria(keyword, category, page, size)
        );
        return ResponseEntity.ok(ApiResponse.ok(products));
    }

    @PostMapping("/dummy")
    public ResponseEntity<ApiResponse> saveDummyProd(@RequestBody ProdRequest request){
        prodService.saveDummyProd(request.getCount());
        return ResponseEntity.ok(ApiResponse.ok("success", null));
    }


    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<ProdResponse>>> getProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        PageResponse<ProdResponse> products = prodService.getAllProducts(page, size);
        return ResponseEntity.ok(ApiResponse.ok(products));
    }

}
