package com.product_search.product_search.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtProvider jwtProvider;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)throws ServletException, IOException {
        String token = resolveToken(request);

        if (token != null && jwtProvider.validateToken(token)) {String loginId = jwtProvider.getLoginId(token);UsernamePasswordAuthenticationToken auth =        new UsernamePasswordAuthenticationToken(loginId, null, List.of());SecurityContextHolder.getContext().setAuthentication(auth);
        }

        chain.doFilter(request, response);
    }

    private String resolveToken(HttpServletRequest request) {
        // 1. 쿠키에서 먼저 찾기
        if (request.getCookies() != null) {return Arrays.stream(request.getCookies())        .filter(c -> "accessToken".equals(c.getName()))        .map(Cookie::getValue)        .findFirst()        .orElse(null);
        }
        // 2. Authorization 헤더에서 찾기 (Swagger 테스트용)
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {return header.substring(7);
        }
        return null;
    }
}
