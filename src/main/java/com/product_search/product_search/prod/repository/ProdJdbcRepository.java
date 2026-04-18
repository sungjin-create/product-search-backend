package com.product_search.product_search.prod.repository;

import com.product_search.product_search.prod.entity.Prod;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ProdJdbcRepository {

    private final JdbcTemplate jdbcTemplate;

    public void saveAll(List<Prod> prods) {
        String sql = "INSERT INTO prod (product_id, name, brand, product_name, category, description) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        jdbcTemplate.batchUpdate(sql, prods, 500, (ps, prod) -> {
            ps.setString(1, prod.getProductId());
            ps.setString(2, prod.getName());
            ps.setString(3, prod.getBrand());
            ps.setString(4, prod.getProductName());
            ps.setString(5, prod.getCategory());
            ps.setString(6, prod.getDescription());
        });
    }

    public long count() {
        Long count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM prod", Long.class);
        return count != null ? count : 0;
    }

    public List<Prod> findAllWithOffset(int offset, int limit) {
        String sql = "SELECT * FROM prod ORDER BY id LIMIT ? OFFSET ?";
        return jdbcTemplate.query(sql,
                (rs, rowNum) -> {
                    Prod prod = new Prod();
                    prod.setId(rs.getLong("id"));
                    prod.setProductId(rs.getString("product_id"));
                    prod.setName(rs.getString("name"));
                    prod.setBrand(rs.getString("brand"));
                    prod.setProductName(rs.getString("product_name"));
                    prod.setCategory(rs.getString("category"));
                    prod.setDescription(rs.getString("description"));
                    return prod;
                },
                limit, offset
        );
    }

    public List<Prod> findByKeyword(String keyword) {

        String sql = "SELECT * FROM prod WHERE ( " +
                "name LIKE ? OR " +
                "brand LIKE ? OR " +
                "product_name LIKE ? OR " +
                "category LIKE ? OR " +
                "description LIKE ? " +
                ")";

        String pattern = "%" + keyword + "%";

        return jdbcTemplate.query(sql,
                (rs, rowNum) -> {
                    Prod prod = new Prod();
                    prod.setId(rs.getLong("id"));
                    prod.setName(rs.getString("name"));
                    prod.setBrand(rs.getString("brand"));
                    prod.setCategory(rs.getString("product_name"));
                    prod.setProductName(rs.getString("category"));
                    prod.setProductName(rs.getString("description"));
                    return prod;
                },
                pattern, pattern, pattern, pattern, pattern  // ?가 4개이므로 4번 전달
        );

    }

}
