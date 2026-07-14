package org.zerock.baknupage.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.zerock.baknupage.dto.logininputdto;
import org.zerock.baknupage.dto.notifydto;
import org.zerock.baknupage.entity.member;
import org.zerock.baknupage.entity.notify;
import org.zerock.baknupage.repository.memberrepository;
import org.zerock.baknupage.repository.notifyrepository;

import java.util.List;
import java.util.stream.Collectors;
@Service
@Log4j2
@RequiredArgsConstructor
@Transactional

public class notifyservice {

    private ModelMapper modelMapper;
    @Autowired
    private notifyrepository notifyrepository;
    public List<notifydto> readall(){
        List<notify> result = notifyrepository.findAll();
        List<notifydto> notifydto = result.stream()
                .map(notify -> modelMapper.map(notify, notifydto.class))
                .collect(Collectors.toList());
        return notifydto;
    }

}