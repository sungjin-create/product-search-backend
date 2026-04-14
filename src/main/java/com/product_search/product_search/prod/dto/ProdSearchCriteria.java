package com.product_search.product_search.prod.dto;

public record ProdSearchCriteria(
	String keyword,
	String category,
	int page,
	int size
) {
}
