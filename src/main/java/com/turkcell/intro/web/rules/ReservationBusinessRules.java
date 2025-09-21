package com.turkcell.intro.web.rules;

import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.entity.Book;
import com.turkcell.intro.web.entity.Member;
import com.turkcell.intro.web.entity.Reservation;
import com.turkcell.intro.web.enums.ReservationStatus;
import com.turkcell.intro.web.repository.ReservationRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

/**
 * Rezervasyon iş kuralları
 */
@Component
public class ReservationBusinessRules {
    private final ReservationRepository reservationRepository;

    public ReservationBusinessRules(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    /**
     * Rezervasyonun aktif olması kuralı
     */
    public void reservationMustBeActive(int reservationId) {
        Reservation reservation = reservationRepository
                .findById(reservationId)
                .orElseThrow(() -> new BusinessException("Rezervasyon " + reservationId + " bulunamadı!"));

        if (reservation.getStatus() != ReservationStatus.ACTIVE)
            throw new BusinessException("Rezervasyon " + reservationId + "  aktif degil!");
    }

    /**
     * 1. availableCopies > 0 ise rezervasyon açılabilir.
     */
    public void bookMustHaveAvailableCopies(Book book) {
        if (book.getAvailableCopies() <= 0) {
            throw new BusinessException("Rezervasyon yalnızca mevcut kopya sayısı 0'dan büyük olduğunda açılabilir!");
        }
    }

    /**
     * 2. Kitap stok gelir/ödünç iade olursa ilk ACTIVE rezervasyona 24 saat pickup (expireAt) atanır.
     */
    public void assignPickupWindowToFirstActiveReservation(Book book) {
        if (book.getAvailableCopies() > 0) {
            List<Reservation> reservations = reservationRepository.findActiveReservationsByBookId(book.getId());
            for (Reservation reservation : reservations) {
                if (reservation.getExpireAt() == null) {
                    LocalDateTime expireDateTime = LocalDateTime.now().plusHours(24);
                    reservation.setExpireAt(Date.from(expireDateTime.atZone(ZoneId.systemDefault()).toInstant()));
                    reservationRepository.save(reservation);
                    break;
                }
            }
        }
    }

    /**
     * 3. Üyenin aynı kitap için aktif rezervasyonu birden fazla olamaz.
     */
    public void memberCannotHaveMultipleActiveReservationsForMemberBook(Member member, Book book) {
        List<Reservation> reservations = reservationRepository.findActiveReservationsByBookIdAndMemberId(
                book.getId(), member.getId());
        if (!reservations.isEmpty()) {
            throw new BusinessException("Üyenin bu kitap için zaten aktif bir rezervasyonu var!");
        }
    }

    /**
     * 4. expireAt geçerse rezervasyon CANCELLED olur, sıradaki rezervasyona geçilir.
     */
    public void checkAndCancelExpiredReservations(Book book) {
        List<Reservation> reservations = reservationRepository.findActiveReservationsByBookId(book.getId());
        for (Reservation reservation : reservations) {
            if (reservation.getExpireAt() != null) {
                Date now = new Date();
                if (now.after(reservation.getExpireAt())) {
                    reservation.setStatus(ReservationStatus.CANCELLED);
                    reservationRepository.save(reservation);
                }
            }
        }
    }
}