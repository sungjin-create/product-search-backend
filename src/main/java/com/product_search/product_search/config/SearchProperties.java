package com.product_search.product_search.config;

import com.product_search.product_search.prod.search.ProdSearchEngine;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "search")
public record SearchProperties(
	ProdSearchEngine defaultEngine
) {

	public SearchProperties {
		if (defaultEngine == null) {
			defaultEngine = ProdSearchEngine.DB;
		}
	}

}
