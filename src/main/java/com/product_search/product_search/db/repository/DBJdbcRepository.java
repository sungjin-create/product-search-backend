package com.product_search.product_search.db.repository;

import com.product_search.product_search.prod.entity.Prod;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class DBJdbcRepository {

    private final JdbcTemplate jdbcTemplate;

    public List<Prod> findByKeyword(String keyword) {

        String sql = """
            SELECT id, name, brand, product_name, category, description
            FROM prod
            WHERE name LIKE ?
               OR brand LIKE ?
               OR product_name LIKE ?
               OR category LIKE ?
               OR description LIKE ?
        """;

        String pattern = "%" + keyword + "%";

        return jdbcTemplate.query(sql, prodRowMapper,
                pattern, pattern, pattern, pattern, pattern);
    }

    private final RowMapper<Prod> prodRowMapper = (rs, rowNum) -> {
        Prod prod = new Prod();
        prod.setId(rs.getLong("id"));
        prod.setName(rs.getString("name"));
        prod.setBrand(rs.getString("brand"));
        prod.setProductName(rs.getString("product_name"));
        prod.setCategory(rs.getString("category"));
        prod.setDescription(rs.getString("description"));
        return prod;
    };
}
