package com.turkcell.intro.web.repository;

import com.turkcell.intro.web.entity.MembershipLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MembershipLevelRepository extends JpaRepository<MembershipLevel, Integer> {
    Optional<MembershipLevel> findByName(String name);
    
    @Query("SELECT m FROM MembershipLevel m WHERE m.name = :name AND m.id != :id")
    Optional<MembershipLevel> findByNameAndIdNot(@Param("name") String name, @Param("id") int id);
}