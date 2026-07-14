package org.zerock.baknupage.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.zerock.baknupage.dto.MenuImageResponseDto;
import org.zerock.baknupage.dto.TokenResponseDto;
import org.zerock.baknupage.dto.logininputdto;
import org.zerock.baknupage.entity.member;
import org.zerock.baknupage.jwt.JwtTokenProvider;
import org.zerock.baknupage.service.memberservice;
import org.zerock.baknupage.service.notifyservice;

@RestController
@RequestMapping("/api/login")
@RequiredArgsConstructor
public class logincontroller {

    private final memberservice memberService;
    private final JwtTokenProvider jwtTokenProvider;

    @PostMapping
    public ResponseEntity<TokenResponseDto> login(@Valid @RequestBody logininputdto dto) {

        // 1. 아이디/비번 확인 → 있으면 Member 반환
        member member = memberService.login(dto);

        // 2. 토큰 생성
        String token = jwtTokenProvider.createToken(member.getLoginid(), member.getId());

        // 3. 응답
        TokenResponseDto response = TokenResponseDto.builder()
                .accessToken(token)
                .build();

        return ResponseEntity.ok(response);
    }
}