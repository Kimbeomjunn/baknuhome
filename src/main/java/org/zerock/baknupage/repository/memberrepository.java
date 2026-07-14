package org.zerock.baknupage.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.zerock.baknupage.entity.member;

import java.util.Optional;

public interface memberrepository extends JpaRepository<member, Long> {
    Optional<member> findByLoginid(String loginid);

}