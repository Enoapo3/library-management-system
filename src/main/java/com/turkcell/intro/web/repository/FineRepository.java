package com.turkcell.intro.web.repository;

import com.turkcell.intro.web.entity.Fine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Ceza veri erişim katmanı
 */
@Repository
public interface FineRepository extends JpaRepository<Fine, Integer> {
    /**
     * Üye kimliğine göre cezaları bulma
     */
    List<Fine> findByMemberId(int memberId);
    
    /**
     * Ödeme durumuna göre cezaları bulma
     */
    List<Fine> findByPaid(boolean paid);
}