package org.zerock.baknupage.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.zerock.baknupage.entity.member;
import org.zerock.baknupage.entity.notify;

public interface notifyrepository extends JpaRepository<notify, Long> {

}