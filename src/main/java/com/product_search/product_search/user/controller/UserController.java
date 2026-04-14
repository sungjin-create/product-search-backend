package com.product_search.product_search.user.controller;

import com.product_search.product_search.common.response.ApiResponse;
import com.product_search.product_search.common.util.CookieUtil;
import com.product_search.product_search.user.dto.LoginRequest;
import com.product_search.product_search.user.dto.LoginResponse;
import com.product_search.product_search.user.dto.RegisterUser;
import com.product_search.product_search.user.dto.UserResponse;
import com.product_search.product_search.user.service.UserService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Void>> register(@RequestBody RegisterUser request) {
        userService.register(request.getLoginId(), request.getName(), request.getEmail(), request.getPassword());
        return ResponseEntity.ok(ApiResponse.ok("회원가입이 완료되었습니다.", null));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Void>> login(@RequestBody LoginRequest request,                                       HttpServletResponse response) {
        LoginResponse loginResponse = userService.login(request.getLoginId(), request.getPassword());
        response.addCookie(CookieUtil.createAccessTokenCookie(loginResponse.getAccessToken()));
        return ResponseEntity.ok(ApiResponse.ok("로그인이 완료되었습니다.", null));
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> me(@AuthenticationPrincipal String loginId) {
        return ResponseEntity.ok(ApiResponse.ok(userService.me(loginId)));
    }
}
