package org.zerock.baknupage.service;

import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.zerock.baknupage.dto.logininputdto;
import org.zerock.baknupage.entity.member;
import org.zerock.baknupage.repository.memberrepository;


import java.util.List;
import java.util.stream.Collectors;

@Service
@Log4j2
@RequiredArgsConstructor
@Transactional

public class memberservice {

    private ModelMapper modelMapper;
    @Autowired
    private memberrepository memberrepository;
    public member login(logininputdto dto) {
        member member = memberrepository.findByLoginid(dto.getLoginid())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 아이디입니다."));

        // 평문 비교
        if (!member.getPassword().equals(dto.getPassword())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        return member;
    }
}