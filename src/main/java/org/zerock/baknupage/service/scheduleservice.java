package org.zerock.baknupage.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.zerock.baknupage.dto.logininputdto;
import org.zerock.baknupage.dto.notifydto;
import org.zerock.baknupage.dto.scheduledto;
import org.zerock.baknupage.entity.member;
import org.zerock.baknupage.entity.notify;
import org.zerock.baknupage.entity.schedule;
import org.zerock.baknupage.repository.memberrepository;
import org.zerock.baknupage.repository.notifyrepository;
import org.zerock.baknupage.repository.schedulerepository;

import java.util.List;
import java.util.stream.Collectors;
@Service
@Log4j2
@RequiredArgsConstructor
@Transactional

public class scheduleservice {

    private ModelMapper modelMapper;
    @Autowired
    private schedulerepository schedulerepository;
    public List<scheduledto> readall(){
        List<schedule> result = schedulerepository.findAll();
        List<scheduledto> scheduledto = result.stream()
                .map(schedule -> modelMapper.map(schedule, scheduledto.class))
                .collect(Collectors.toList());
        return scheduledto;
    }

}