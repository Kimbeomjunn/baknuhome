package org.zerock.baknupage.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.zerock.baknupage.entity.schedule;

public interface schedulerepository extends JpaRepository<schedule, Long> {

}