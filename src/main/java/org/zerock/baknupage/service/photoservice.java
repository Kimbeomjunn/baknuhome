package org.zerock.baknupage.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.zerock.baknupage.dto.logininputdto;
import org.zerock.baknupage.dto.notifydto;
import org.zerock.baknupage.dto.photodto;
import org.zerock.baknupage.entity.Phototype;
import org.zerock.baknupage.entity.member;
import org.zerock.baknupage.entity.notify;
import org.zerock.baknupage.entity.photo;
import org.zerock.baknupage.repository.memberrepository;
import org.zerock.baknupage.repository.notifyrepository;
import org.zerock.baknupage.repository.photorepository;

import java.util.List;
import java.util.stream.Collectors;
@Service
@Log4j2
@RequiredArgsConstructor
@Transactional

public class photoservice {

    private ModelMapper modelMapper;
    @Autowired
    private photorepository photorepository;
    public List<photodto> allphoto(){
        List<photo> photos = photorepository.findByType(Phototype.GROUP);
        return photos.stream()
                .map(photo -> modelMapper.map(photo, photodto.class))
                .toList();
    }

    public List<photodto> personalphoto(long id){
        List<photo> photos = photorepository.findByMember_Id(id);

        return photos.stream()
                .map(photo -> modelMapper.map(photo, photodto.class))
                .toList();
    }

}