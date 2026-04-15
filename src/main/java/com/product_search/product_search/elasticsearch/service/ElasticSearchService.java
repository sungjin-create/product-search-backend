package com.product_search.product_search.elasticsearch.service;

import com.product_search.product_search.elasticsearch.entity.ProdDocument;
import com.product_search.product_search.elasticsearch.respository.ProdElasticsearchRepository;
import com.product_search.product_search.prod.entity.Prod;
import com.product_search.product_search.prod.repository.ProdJdbcRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ElasticSearchService {

    private final ProdElasticsearchRepository prodElasticsearchRepository;
    private final ProdJdbcRepository prodJdbcRepository;

    private static final int BATCH_SIZE = 5000;

    public void syncFromDb() {
        long total = prodJdbcRepository.count();
        log.info("DB 전체 건수: {}건, 배치 크기: {}건", total, BATCH_SIZE);

        long synced = 0;
        int offset = 0;

        while (offset < total) {
            List<Prod> prods = prodJdbcRepository.findAllWithOffset(offset, BATCH_SIZE);
            if (prods.isEmpty()) break;

            List<ProdDocument> documents = prods.stream()
                    .map(prod -> new ProdDocument(
                            prod.getId(),
                            prod.getProductId(),
                            prod.getName(),
                            prod.getBrand(),
                            prod.getProductName(),
                            prod.getCategory(),
                            prod.getCreatTime()
                    ))
                    .toList();

            prodElasticsearchRepository.saveAll(documents);
            synced += documents.size();
            offset += BATCH_SIZE;

            log.info("진행률: {}/{} ({}%)", synced, total, synced * 100 / total);
        }

        log.info("ES 동기화 완료: 총 {}건", synced);
    }

    public void search(String keyword) {

        int warmupCount = 100;
        int measureCount = 1000;
        int batchSize = 100;

        long maxTime = Long.MIN_VALUE;
        long minTime = Long.MAX_VALUE;

        // 워밍업
        for (int i = 0; i < warmupCount; i++) {
            prodElasticsearchRepository.findByKeyword(keyword);
        }

        long totalNanos = 0;
        long batchTotalNanos = 0;
        int searchTotal = 0;

        System.out.println("==============================================");
        System.out.printf("%-12s %-20s %-20s%n", "구간", "100건 평균(ms)", "전체 평균(ms)");
        System.out.println("==============================================");

        for (int i = 1; i <= measureCount; i++) {
            long start = System.nanoTime();

            List<ProdDocument> prodList = prodElasticsearchRepository.findByKeyword(keyword);
            searchTotal= prodList.size();

            long end = System.nanoTime();
            long elapsedNanos = end - start;

            if(elapsedNanos > maxTime) {
                maxTime = elapsedNanos / 1_000_000;
            }
            if(elapsedNanos < minTime) {
                minTime = elapsedNanos / 1_000_000;;
            }

            totalNanos += elapsedNanos;
            batchTotalNanos += elapsedNanos;

            if (i % batchSize == 0) {
                double batchAvgMs = batchTotalNanos / 1_000_000.0 / batchSize;
                double totalAvgMs = totalNanos / 1_000_000.0 / i;

                System.out.printf("%-12s %-20.3f %-20.3f%n",
                        (i - batchSize + 1) + "~" + i,
                        batchAvgMs,
                        totalAvgMs);

                batchTotalNanos = 0;
            }
        }
        System.out.println("----------------------------------------------");
        System.out.println("최소 소요 시간 = " + minTime + "ms");
        System.out.println("최대 소요 시간 = " + maxTime + "ms");
        System.out.println("검색 갯수 = " + searchTotal + "개");
        System.out.println("==============================================");

    }
}
