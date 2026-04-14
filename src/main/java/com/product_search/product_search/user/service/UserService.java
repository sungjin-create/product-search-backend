package com.product_search.product_search.user.service;


import com.product_search.product_search.security.JwtProvider;
import com.product_search.product_search.user.dto.LoginResponse;
import com.product_search.product_search.user.dto.UserResponse;
import com.product_search.product_search.user.entity.User;
import com.product_search.product_search.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    public void register(String loginId, String name, String email, String password) {
        if (userRepository.existsByLoginId(loginId)) {throw new IllegalArgumentException("이미 사용 중인 아이디입니다.");
        }
        if (userRepository.existsByEmail(email)) {throw new IllegalArgumentException("이미 사용 중인 이메일입니다.");
        }

        User user = User.builder()    .loginId(loginId)    .name(name)    .email(email)    .password(passwordEncoder.encode(password))    .build();

        userRepository.save(user);
    }

    public LoginResponse login(String loginId, String password) {
        User user = userRepository.findByLoginId(loginId)    .orElseThrow(() -> new IllegalArgumentException("아이디 또는 비밀번호가 올바르지 않습니다."));

        if (!passwordEncoder.matches(password, user.getPassword())) {throw new IllegalArgumentException("아이디 또는 비밀번호가 올바르지 않습니다.");
        }

        String token = jwtProvider.generateToken(loginId);
        return new LoginResponse(token);
    }

    public UserResponse me(String loginId) {
        User user = userRepository.findByLoginId(loginId)    .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));
        return new UserResponse(user);
    }
}
