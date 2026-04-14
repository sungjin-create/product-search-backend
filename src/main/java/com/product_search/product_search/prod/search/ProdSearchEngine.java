package com.product_search.product_search.prod.search;

public enum ProdSearchEngine {
	DB,
	ELASTIC;

	public static ProdSearchEngine from(String value) {
		for (ProdSearchEngine engine : values()) {
			if (engine.name().equalsIgnoreCase(value)) {
				return engine;
			}
		}

		throw new IllegalArgumentException("Unsupported search engine: " + value);
	}
}
