package com.turkcell.intro.web.repository;

import com.turkcell.intro.web.entity.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Personel veri erişim katmanı
 */
@Repository
public interface StaffRepository extends JpaRepository<Staff, Integer> {
    /**
     * Ada ve soyada göre personel bulma
     */
    Optional<Staff> findByFirstNameAndLastName(String firstName, String lastName);
}