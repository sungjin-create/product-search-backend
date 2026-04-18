package com.product_search.product_search.elasticsearch.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import org.springframework.data.elasticsearch.annotations.Setting;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(indexName = "prod")
@Setting(settingPath = "/elasticsearch/prod-settings.json")
public class ProdDocument {

    @Id
    private Long id;

    @Field(type = FieldType.Keyword)
    private String productId;

    @Field(type = FieldType.Text, analyzer = "prod_text_analyzer")
    private String name;

    @Field(type = FieldType.Text, analyzer = "prod_text_analyzer")
    private String brand;

    @Field(type = FieldType.Text, analyzer = "prod_text_analyzer")
    private String productName;

    @Field(type = FieldType.Text, analyzer = "prod_text_analyzer")
    private String category;

    @Field(type = FieldType.Text, analyzer = "prod_text_analyzer")
    private String description;

}
