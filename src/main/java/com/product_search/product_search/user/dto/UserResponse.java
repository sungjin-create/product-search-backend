package com.product_search.product_search.user.dto;

import com.product_search.product_search.user.entity.User;
import lombok.Getter;

@Getter
public class UserResponse {
    private final Long id;
    private final String loginId;
    private final String name;
    private final String email;

    public UserResponse(User user) {
        this.id = user.getId();
        this.loginId = user.getLoginId();
        this.name = user.getName();
        this.email = user.getEmail();
    }
}
