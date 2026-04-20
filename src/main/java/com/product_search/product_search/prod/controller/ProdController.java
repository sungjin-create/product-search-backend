package com.product_search.product_search.prod.controller;

import com.product_search.product_search.prod.service.ProdService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/db")
public class ProdController {

    private final ProdService prodService;

    //더미데이터 생성
    @PostMapping("/dummy")
    public ResponseEntity saveDummyProd(@RequestParam int count){
        prodService.saveDummyProd(count);
        return ResponseEntity.ok("success");
    }

}
