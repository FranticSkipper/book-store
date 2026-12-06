package com.book.store.service;

import com.book.store.dto.external.UserLoginRequestDto;
import com.book.store.dto.internal.UserLoginResponseDto;

public interface AuthenticationService {
    UserLoginResponseDto authenticate(UserLoginRequestDto userLoginRequestDto);
}
