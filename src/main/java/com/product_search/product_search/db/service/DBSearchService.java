package com.product_search.product_search.db.service;

import com.product_search.product_search.db.repository.DBJdbcRepository;
import com.product_search.product_search.prod.entity.Prod;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class DBSearchService {

	private final DBJdbcRepository dbJdbcRepository;

	//성능 측정
	public void search(Function<String, List<Prod>> searchFn, String keyword) {

		int warmupCount = 100;
		int measureCount = 1000;
		int batchSize = 100;

		long maxTime = Long.MIN_VALUE;
		long minTime = Long.MAX_VALUE;

		// 워밍업
		for (int i = 0; i < warmupCount; i++) {
			searchFn.apply(keyword);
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

			List<Prod> prodList = searchFn.apply(keyword);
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


				System.out.printf("%-12s %-20.3f %n",
						(i - batchSize + 1) + "~" + i,
						batchAvgMs);

				batchTotalNanos = 0;
			}

		}
		totalAvgMs = totalNanos / 1_000_000.0 / measureCount;
		System.out.println("----------------------------------------------");
		System.out.printf("전체 평균 소요 시간 =  %-20.3f ms %n", totalAvgMs);
		System.out.println("최소 소요 시간 = " + minTime + "ms");
		System.out.println("최대 소요 시간 = " + maxTime + "ms");
		System.out.println("검색 갯수 = " + searchTotal + "개");
		System.out.println("==============================================");

	}

	public List<Prod> findByKeyword(String keyword) {
		return dbJdbcRepository.findByKeyword(keyword);
	}
}
