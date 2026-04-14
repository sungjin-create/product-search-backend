package com.product_search.product_search.prod.search;

import com.product_search.product_search.common.response.PageResponse;
import com.product_search.product_search.prod.dto.ProdResponse;
import com.product_search.product_search.prod.dto.ProdSearchCriteria;
import com.product_search.product_search.prod.entity.Prod;
import com.product_search.product_search.prod.repository.ProdRepository;
import com.product_search.product_search.prod.service.ProdService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DbProdSearchService implements ProdSearchService {

	private static final int DEFAULT_PAGE_SIZE = 10;
	private static final int MAX_PAGE_SIZE = 100;

	private final ProdRepository prodRepository;
	private final ProdService prodService;

	@Override
	public ProdSearchEngine supportedEngine() {
		return ProdSearchEngine.DB;
	}

	@Override
	public PageResponse<ProdResponse> search(ProdSearchCriteria criteria) {
		String keyword = normalize(criteria.keyword());
		String keywordPattern = "%" + keyword.trim().toLowerCase() + "%";

		Pageable pageable = PageRequest.of(
			Math.max(criteria.page(), 0),
			normalizeSize(criteria.size())
		);

		Page<Prod> prodPage = prodRepository.search(keywordPattern, pageable);

		return prodService.toPageResponse(prodPage, pageable);
	}

	private String normalize(String value) {
		if (value == null) {
			return null;
		}

		String trimmed = value.trim();
		return trimmed.isEmpty() ? null : trimmed;
	}

	private int normalizeSize(int size) {
		if (size <= 0) {
			return DEFAULT_PAGE_SIZE;
		}

		return Math.min(size, MAX_PAGE_SIZE);
	}

}
