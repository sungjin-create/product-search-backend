package com.product_search.product_search.elasticsearch.service;

import com.product_search.product_search.elasticsearch.entity.ProdDocument;
import com.product_search.product_search.elasticsearch.respository.ProdElasticsearchRepository;
import com.product_search.product_search.prod.entity.Prod;
import com.product_search.product_search.prod.repository.ProdJdbcRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.elasticsearch.core.IndexOperations;
import org.springframework.stereotype.Service;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHits;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ElasticSearchService {

    private final ProdElasticsearchRepository prodElasticsearchRepository;
    private final ProdJdbcRepository prodJdbcRepository;
    private final ElasticsearchOperations elasticsearchOperations;

    private static final int BATCH_SIZE = 50000;

    public void syncFromDb() {

        deleteIndex();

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
                            prod.getDescription()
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
            searchByKeyword(keyword);
        }

        long totalNanos = 0;
        long batchTotalNanos = 0;
        int searchTotal = 0;
        double totalAvgMs = 0;

        System.out.println("==============================================");
        System.out.printf("%-12s %-20s %n", "구간", "100건 평균(ms)");
        System.out.println("==============================================");

        for (int i = 1; i <= measureCount; i++) {
            long start = System.nanoTime();

            List<ProdDocument> prodList = searchByKeyword(keyword);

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
            searchTotal = prodList.size();


            if (i % batchSize == 0) {
                double batchAvgMs = batchTotalNanos / 1_000_000.0 / batchSize;


                System.out.printf("%-12s %-20.3f %n",
                        (i - batchSize + 1) + "~" + i,
                        batchAvgMs);

                batchTotalNanos = 0;
            }
        }

        totalAvgMs = totalNanos / 1_000_000.0 / measureCount;
        System.out.println("----------------------------------------------");
        System.out.printf("전체 평균 소요 시간 = %-20.3f ms %n",totalAvgMs);
        System.out.println("최소 소요 시간 = " + minTime + "ms");
        System.out.println("최대 소요 시간 = " + maxTime + "ms");
        System.out.println("최종 검색 갯수 = " + searchTotal + "개");
        System.out.println("==============================================");
    }

    private List<ProdDocument> searchByKeyword(String keyword) {
        NativeQuery query = NativeQuery.builder()
                .withQuery(q -> q.bool(b -> b
                        .should(s -> s.match(m -> m.field("name")
                                        .query(keyword)
                                        .boost(3.0f).fuzziness("AUTO")))
                        .should(s -> s.match(m -> m.field("productName")
                                .query(keyword)
                                .boost(2.0f)))
                        .should(s -> s.match(m -> m.field("brand")
                                .query(keyword)
                                .boost(2.0f)))
                        .should(s -> s.match(m -> m.field("category")
                                .query(keyword)))
                        .should(s -> s.match(m -> m.field("description")
                                .query(keyword)
                                .boost(2.0f)
                                .fuzziness("AUTO")))
                        .minimumShouldMatch("1")
                ))
                .build();

        SearchHits<ProdDocument> hits = elasticsearchOperations.search(query, ProdDocument.class);
        return hits.stream()
                .map(hit -> hit.getContent())
                .toList();
    }

    private void deleteIndex(){
        IndexOperations indexOps = elasticsearchOperations.indexOps(ProdDocument.class);
        if (indexOps.exists()) {
            indexOps.delete();
            indexOps.createWithMapping();
        }
    }
}
