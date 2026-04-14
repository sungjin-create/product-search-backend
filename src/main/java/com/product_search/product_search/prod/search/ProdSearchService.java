package com.product_search.product_search.prod.search;

import com.product_search.product_search.common.response.PageResponse;
import com.product_search.product_search.prod.dto.ProdResponse;
import com.product_search.product_search.prod.dto.ProdSearchCriteria;

public interface ProdSearchService {

	ProdSearchEngine supportedEngine();

	PageResponse<ProdResponse> search(ProdSearchCriteria criteria);

}
