package com.product_search.product_search.prod.service;

import com.product_search.product_search.prod.repository.ProdJdbcRepository;
import com.product_search.product_search.prod.util.FakerDummyData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProdService {

    private final ProdJdbcRepository prodJdbcRepository;
    private final FakerDummyData fakerDummyData;

    public void saveDummyProd(int dummyCount){
        prodJdbcRepository.saveAll(fakerDummyData.createDummyProd(dummyCount));
    }

}
