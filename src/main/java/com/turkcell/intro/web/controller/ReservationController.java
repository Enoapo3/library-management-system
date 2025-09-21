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

@RestController
@RequestMapping("/api/v1/reservations")
public class ReservationController {
    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    /**
     * Creates a new reservation.
     *
     * @param request the request body containing reservation details
     * @return a {@link CreatedReservationResponse} representing the newly created reservation
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreatedReservationResponse add(@Valid @RequestBody CreateReservationRequest request) {
        return reservationService.add(request);
    }

    /**
     * Cancels an active reservation by its ID.
     *
     * @param id the unique identifier of the reservation to cancel
     */
    @PostMapping("/{id}/cancel")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelReservation(@PathVariable int id) {
        reservationService.cancelReservation(id);
    }

    /**
     * Fulfills the next active reservation when stock is available or a loan is returned.
     *
     * @param bookId the unique identifier of the book to check and assign to the next reservation
     */
    @PostMapping("/fulfill-next")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void fulfillNextReservation(@RequestParam int bookId) {
        reservationService.fulfillNextReservation(bookId);
    }

    /**
     * Updates an existing reservation.
     *
     * @param request the request body containing updated reservation details
     */
    @PutMapping
    public void update(@Valid @RequestBody UpdateReservationRequest request) {
        reservationService.update(request);
    }

    /**
     * Retrieves a reservation by its ID.
     *
     * @param id the unique identifier of the reservation
     * @return a {@link GetByIdReservationResponse} containing reservation details
     */
    @GetMapping("{id}")
    public GetByIdReservationResponse getById(@PathVariable int id) {
        return reservationService.getById(id);
    }

    /**
     * Retrieves all reservations.
     *
     * @return a list of {@link GetAllReservationResponse} objects
     */
    @GetMapping
    public List<GetAllReservationResponse> getAll() {
        return reservationService.getAll();
    }

    /**
     * Deletes a reservation by its ID.
     *
     * @param id the unique identifier of the reservation to delete
     */
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        reservationService.delete(id);
    }
}