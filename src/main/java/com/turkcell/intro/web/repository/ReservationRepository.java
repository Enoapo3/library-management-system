package com.turkcell.intro.web.repository;

import com.turkcell.intro.web.entity.Reservation;
import com.turkcell.intro.web.enums.ReservationStatus;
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
    @Query("SELECT r FROM Reservation r WHERE r.status = 'ACTIVE'")
    List<Reservation> findActiveReservations();
    
    /**
     * Belirli bir kitap için aktif rezervasyonları bulma
     */
    @Query("SELECT r FROM Reservation r WHERE r.book.id = :bookId AND r.status = 'ACTIVE' ORDER BY r.reservationId")
    List<Reservation> findActiveReservationsByBookId(int bookId);
    
    /**
     * Belirli bir kitap ve üye için aktif rezervasyonları bulma
     */
    @Query("SELECT r FROM Reservation r WHERE r.book.id = :bookId AND r.member.id = :memberId AND r.status = 'ACTIVE'")
    List<Reservation> findActiveReservationsByBookIdAndMemberId(int bookId, int memberId);

    /**
     * Tüm rezervasyonları üye bilgileriyle birlikte getirme
     */
    @Query("SELECT r FROM Reservation r JOIN FETCH r.member")
    List<Reservation> findAllWithMember();

    /**
     * Tüm rezervasyonları üye ve kitap bilgileriyle birlikte getirme
     */
    @Query("SELECT r FROM Reservation r JOIN FETCH r.member JOIN FETCH r.book")
    List<Reservation> findAllWithMemberAndBook();
}