package com.product_search.product_search.prod.util;

import com.product_search.product_search.prod.entity.Prod;
import net.datafaker.Faker;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Component
public class FakerDummyData {

    private static final List<String> CATEGORIES = List.of("전자기기",
            "스마트폰","태블릿","노트북","데스크탑","모니터",
            "주변기기","키보드","마우스","이어폰","헤드폰","스피커",
            "카메라","가전","주방가전","생활가전","계절가전","가구",
            "침실가구","거실가구","수납가구","인테리어","조명","침구",
            "홈데코","생활용품","욕실용품","청소용품","주방용품","세탁용품",
            "식품","신선식품","가공식품","음료","간식","건강식품","패션",
            "남성의류","여성의류","유아동의류","신발","가방","잡화","액세서리",
            "뷰티","스킨케어","메이크업","헤어케어","바디케어","향수","스포츠",
            "헬스","요가","러닝","자전거","캠핑","등산","레저","자동차용품","공구",
            "반려동물용품","문구","도서","완구","취미","게임","음반","공연","유아용품"
    );

    public List<Prod> createDummyProd(int count){

        List<Prod> prodList = new ArrayList<>();

        for (int i = 0; i < count; i++) {Faker faker = new Faker(new Locale("ko"));
            String productId = faker.regexify("[0-9]{16}");
            String name = faker.commerce().productName();
            String brand = faker.company().name();
            String productName = faker.lorem().characters(2, 5, true)  +
                    " " + faker.commerce().productName();
            String category = CATEGORIES.get(faker.random().nextInt(CATEGORIES.size()));
            String description = String.format(
                    "%s의 %s 카테고리 상품인 %s입니다. %s %s",
                    brand,
                    category,
                    productName,
                    faker.lorem().sentence(2),
                    faker.lorem().sentence(3)
            );
            prodList.add(new Prod(productId, name, brand, productName, category, description));
        }

        return prodList;
    }

}
