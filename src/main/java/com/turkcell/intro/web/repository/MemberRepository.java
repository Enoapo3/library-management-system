package com.turkcell.intro.web.repository;

import com.turkcell.intro.web.entity.Member;
import com.turkcell.intro.web.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Integer> {

    Optional<Member> findByEmail(String email);
    
    // Duruma göre üyeleri bul
    List<Member> findByStatus(Status status);
    
    // Durum ve e-postaya göre üyeleri bul
    List<Member> findByStatusAndEmail(Status status, String email);
    
    // E-posta içeren üyeleri bul
    List<Member> findByEmailContaining(String email);
}