package com.product_search.product_search.user.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String loginId;
    private String password;
}
