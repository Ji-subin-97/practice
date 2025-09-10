package com.crud.practice.service;

import java.util.Optional;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.crud.practice.dto.LoginRequestDTO;
import com.crud.practice.dto.SignUpRequestDTO;
import com.crud.practice.entity.User;
import com.crud.practice.entity.UserRole;
import com.crud.practice.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public String signup(SignUpRequestDTO signUpRequestDTO) {

        String username = signUpRequestDTO.username();
        String password = signUpRequestDTO.password();

        Optional<User> found = userRepository.findByUsername(username);
        if(found.isPresent()) {
            throw new IllegalArgumentException("중복된 사용자 ID 가 존재합니다.");
        }

        String encodedPassword = passwordEncoder.encode(password);

        User user = User.builder()
                .username(username)
                .password(encodedPassword)
                .role(UserRole.USER)
                .build();

        userRepository.save(user);

        return "회원가입 성공";
    }

    @Transactional
    public User login(LoginRequestDTO loginRequestDTO) {

        String username = loginRequestDTO.username();
        String password = loginRequestDTO.password();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("등록되지 않은 사용자 ID 입니다."));

        if(!passwordEncoder.matches(password, user.getPassword())) {
            throw new BadCredentialsException("잘못된 비밀번호입니다.");
        }    
        
        return user;
    }

}
