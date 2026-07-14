package org.zerock.baknupage.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.zerock.baknupage.dto.MenuImageResponseDto;
import org.zerock.baknupage.service.notifyservice;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
@Log4j2
public class menucontroller {
    @GetMapping
    public ResponseEntity<MenuImageResponseDto> getMenuImages() {
        MenuImageResponseDto dto = MenuImageResponseDto.builder()
                .lunchImageUrl("/images/lunch.jpg")
                .snackImageUrl("/images/snack.jpg")
                .build();

        return ResponseEntity.ok(dto);
    }
}