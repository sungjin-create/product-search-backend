package com.product_search.product_search.prod.search;

import com.product_search.product_search.common.response.PageResponse;
import com.product_search.product_search.prod.dto.ProdResponse;
import com.product_search.product_search.prod.dto.ProdSearchCriteria;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ProdSearchFacade {

	private final Map<ProdSearchEngine, ProdSearchService> searchServices;

	public ProdSearchFacade(List<ProdSearchService> searchServices) {
		this.searchServices = new EnumMap<>(ProdSearchEngine.class);
		for (ProdSearchService searchService : searchServices) {
			this.searchServices.put(searchService.supportedEngine(), searchService);
		}
	}

	public PageResponse<ProdResponse> search(ProdSearchEngine engine, ProdSearchCriteria criteria) {
		ProdSearchService searchService = searchServices.get(engine);
		if (searchService == null) {
			throw new IllegalArgumentException("Unsupported search engine: " + engine);
		}

		return searchService.search(criteria);
	}

}
