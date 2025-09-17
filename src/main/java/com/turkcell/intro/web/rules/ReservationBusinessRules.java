package com.turkcell.intro.web.rules;

import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.entity.Reservation;
import com.turkcell.intro.web.repository.ReservationRepository;
import org.springframework.stereotype.Component;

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

        if (!reservation.isActive())
            throw new BusinessException("Rezervasyon " + reservationId + "  aktif degil!");
    }
}