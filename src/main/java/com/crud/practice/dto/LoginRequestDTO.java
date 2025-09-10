package com.crud.practice.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO(
    @NotBlank(message = "사용자ID는 필수 입력 값입니다.")
    String username,

    @NotBlank(message = "비밀번호는 필수 입력 값입니다.")
    String password

) {

}
