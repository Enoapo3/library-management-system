package com.turkcell.intro.web.controller;

import com.turkcell.intro.web.dto.reservation.request.CreateReservationRequest;
import com.turkcell.intro.web.dto.reservation.request.UpdateReservationRequest;
import com.turkcell.intro.web.dto.reservation.response.CreatedReservationResponse;
import com.turkcell.intro.web.dto.reservation.response.GetAllReservationResponse;
import com.turkcell.intro.web.dto.reservation.response.GetByIdReservationResponse;
import com.turkcell.intro.web.enums.ReservationStatus;
import com.turkcell.intro.web.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Rezervasyon kontrol katmanı
 */
@RestController
@RequestMapping("/api/v1/reservations")
public class ReservationController {
    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    /**
     * Rezervasyon ekleme işlemi
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreatedReservationResponse add(@Valid @RequestBody CreateReservationRequest request) {
        return reservationService.add(request);
    }

    /**
     * Rezervasyon iptal etme işlemi
     */
    @PostMapping("/{id}/cancel")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelReservation(@PathVariable int id) {
        reservationService.cancelReservation(id);
    }

    /**
     * Stok/iade durumunda bir sonraki rezervasyonu yerine getirme
     */
    @PostMapping("/fulfill-next")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void fulfillNextReservation(@RequestParam int bookId) {
        reservationService.fulfillNextReservation(bookId);
    }

    /**
     * Rezervasyon güncelleme işlemi
     */
    @PutMapping
    public void update(@Valid @RequestBody UpdateReservationRequest request) {
        reservationService.update(request);
    }

    /**
     * Kimliğe göre rezervasyon getirme işlemi
     */
    @GetMapping("{id}")
    public GetByIdReservationResponse getById(@PathVariable int id) {
        return reservationService.getById(id);
    }

    /**
     * Tüm rezervasyonları getirme işlemi
     */
    @GetMapping
    public List<GetAllReservationResponse> getAll() {
        return reservationService.getAll();
    }

    /**
     * Rezervasyon silme işlemi
     */
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        reservationService.delete(id);
    }
}