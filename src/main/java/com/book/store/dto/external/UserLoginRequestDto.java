package com.book.store.dto.external;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserLoginRequestDto(
        @NotBlank @Email String email,
        @NotBlank String password) {
}
