package org.zerock.baknupage.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.zerock.baknupage.service.notifyservice;
import org.zerock.baknupage.service.scheduleservice;

@RestController
@RequestMapping("/api/schedule")
@RequiredArgsConstructor
@Log4j2
public class schedulecontroller {
    private final scheduleservice scheduleservice;
    @GetMapping()
    public ResponseEntity<?> readAll() {
        return ResponseEntity.ok(scheduleservice.readall()); // 소문자로 호출
    }

}