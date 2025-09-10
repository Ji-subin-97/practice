package com.crud.practice.dto;

import com.crud.practice.entity.UserRole;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignUpRequestDTO(
    @NotBlank(message = "사용자ID는 필수 입력 값입니다.")
    @Size(min = 4, max = 10, message = "사용자ID는 4자 이상 10자 이하로 입력해주세요.")
    String username,

    @NotBlank(message = "비밀번호는 필수 입력 값입니다.")
    @Size(min = 8, max = 20, message = "비밀번호는 8자 이상 20자 이하로 입력해주세요.")
    String password,

    UserRole role
) {
}
