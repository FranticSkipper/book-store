package com.book.store.service.impl;

import com.book.store.dto.external.UserLoginRequestDto;
import com.book.store.dto.internal.UserLoginResponseDto;
import com.book.store.exception.LoginException;
import com.book.store.model.User;
import com.book.store.repository.user.UserRepository;
import com.book.store.security.JwtUtil;
import com.book.store.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public UserLoginResponseDto authenticate(UserLoginRequestDto userLoginRequestDto) {
        User user = userRepository
                .findByEmail(userLoginRequestDto.email())
                .orElseThrow(() -> new LoginException("Can't login. "
                        + "Email is wrong. Params: email="
                        + userLoginRequestDto.email()));

        if (!passwordEncoder.matches(userLoginRequestDto.password(), user.getPassword())) {
            throw new LoginException("Can't login. Password is wrong. Params: password="
                    + userLoginRequestDto.password());
        }

        return new UserLoginResponseDto(jwtUtil.generateToken(user.getUsername()));
    }
}
