package com.turkcell.intro.web.repository;

import com.turkcell.intro.web.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Rezervasyon veri erişim katmanı
 */
@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
    /**
     * Üye kimliğine göre rezervasyon bulma
     */
    List<Reservation> findByMemberId(int memberId);
    
    /**
     * Aktif rezervasyonları bulma
     */
    @Query("SELECT r FROM Reservation r WHERE r.isActive = true")
    List<Reservation> findActiveReservations();
}