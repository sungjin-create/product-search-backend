package com.product_search.product_search.prod.search;

import com.product_search.product_search.common.response.PageResponse;
import com.product_search.product_search.prod.dto.ProdResponse;
import com.product_search.product_search.prod.dto.ProdSearchCriteria;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ElasticProdSearchService implements ProdSearchService {

	@Override
	public ProdSearchEngine supportedEngine() {
		return ProdSearchEngine.ELASTIC;
	}

	@Override
	public PageResponse<ProdResponse> search(ProdSearchCriteria criteria) {
		throw new ResponseStatusException(
			HttpStatus.NOT_IMPLEMENTED,
			"Elasticsearch search is not configured yet."
		);
	}

}
