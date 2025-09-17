package com.turkcell.intro.web.repository;

import com.turkcell.intro.web.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Integer> {
}
