package com.product_search.product_search.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.elasticsearch.client.ClientConfiguration;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchConfiguration;

import java.util.Arrays;

@Configuration
public class ElasticsearchConfig extends ElasticsearchConfiguration {

    @Value("${spring.elasticsearch.uris}")
    private String[] esHost;

    @Override
    public ClientConfiguration clientConfiguration() {
        String[] hosts = Arrays.stream(esHost)
                .map(uri -> uri.replaceFirst("https?://", ""))
                .toArray(String[]::new);

        return ClientConfiguration.builder()
                .connectedTo(hosts)
                .build();
    }
}
