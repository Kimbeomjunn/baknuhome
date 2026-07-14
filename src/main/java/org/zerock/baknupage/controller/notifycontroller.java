package org.zerock.baknupage.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.zerock.baknupage.service.notifyservice;

@RestController
@RequestMapping("/api/notify")
@RequiredArgsConstructor
@Log4j2
public class notifycontroller {
    private final notifyservice notifyservice;
    @GetMapping()
    public ResponseEntity<?> readAll() {
        return ResponseEntity.ok(notifyservice.readall()); // 소문자로 호출
    }

}