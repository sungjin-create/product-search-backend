package com.product_search.product_search.prod.service;

import com.product_search.product_search.common.response.PageResponse;
import com.product_search.product_search.prod.dto.ProdResponse;
import com.product_search.product_search.prod.entity.Prod;
import com.product_search.product_search.prod.repository.ProdRepository;
import com.product_search.product_search.prod.util.FakerDummyData;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProdService {

    private static final int DEFAULT_PAGE_SIZE = 10;
    private static final int MAX_PAGE_SIZE = 100;

    private final ProdRepository prodRepository;
    private final FakerDummyData fakerDummyData;

    public void saveDummyProd(int dummyCount){
        long start = System.currentTimeMillis();

        prodRepository.saveAll(fakerDummyData.createDummyProd(dummyCount));

        long end = System.currentTimeMillis();

        System.out.println("saveDummyProd elapsed = " + (end - start) + "ms");
    }

    public PageResponse<ProdResponse> getAllProducts(int page, int size) {
        Pageable pageable = PageRequest.of(
                Math.max(page, 0),
                normalizeSize(size)
        );
        Page<Prod> prodPage = prodRepository.findAll(pageable);
        return toPageResponse(prodPage, pageable);
    }

    public PageResponse<ProdResponse> toPageResponse(Page<Prod> prodPage, Pageable pageable) {
        int totalProd = Math.toIntExact(prodPage.getTotalElements());
        List<ProdResponse> responses = prodPage.getContent().stream()
                .map(prod -> new ProdResponse(prod, totalProd))
                .toList();

        return PageResponse.from(new PageImpl<>(responses, pageable, prodPage.getTotalElements()));
    }

    private int normalizeSize(int size) {
        if (size <= 0) {
            return DEFAULT_PAGE_SIZE;
        }

        return Math.min(size, MAX_PAGE_SIZE);
    }
}
