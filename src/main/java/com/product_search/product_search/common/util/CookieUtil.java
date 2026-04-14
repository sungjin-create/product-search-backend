package com.product_search.product_search.common.util;

import jakarta.servlet.http.Cookie;

public class CookieUtil {

    public static Cookie createAccessTokenCookie(String token) {
        Cookie cookie = new Cookie("accessToken", token);
        cookie.setHttpOnly(true);   // JS에서 접근 불가
        cookie.setSecure(false);    // HTTPS 환경이면 true로 변경
        cookie.setPath("/");
        cookie.setMaxAge(24 * 60 * 60); // 1일 (초 단위)
        return cookie;
    }

    public static Cookie deleteAccessTokenCookie() {
        Cookie cookie = new Cookie("accessToken", null);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(0); // 즉시 만료
        return cookie;
    }
}
