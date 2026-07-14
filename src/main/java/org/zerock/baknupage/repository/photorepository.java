package org.zerock.baknupage.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.zerock.baknupage.entity.Phototype;
import org.zerock.baknupage.entity.member;
import org.zerock.baknupage.entity.photo;

import java.util.List;

public interface photorepository extends JpaRepository<photo, Long> {
    List<photo> findByType(Phototype type);
    List<photo> findByMember_Id(Long memberId);
}