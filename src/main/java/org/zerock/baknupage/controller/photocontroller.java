package org.zerock.baknupage.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.zerock.baknupage.service.notifyservice;
import org.zerock.baknupage.service.photoservice;

@RestController
@RequestMapping("/api/photo")
@RequiredArgsConstructor
@Log4j2
public class photocontroller {
    private final photoservice photoservice;
    @GetMapping()
    public ResponseEntity<?> readAll() {
        return ResponseEntity.ok(photoservice.allphoto()); // 소문자로 호출
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> readOne(@PathVariable Long id) {
        return ResponseEntity.ok(photoservice.personalphoto(id));
    }

}