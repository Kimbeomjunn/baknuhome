package org.zerock.baknupage.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.zerock.baknupage.entity.member;

public interface memberrepository extends JpaRepository<member, Long> {

}