package com.turkcell.intro.web.service;

import com.turkcell.intro.web.dto.reservation.request.CreateReservationRequest;
import com.turkcell.intro.web.dto.reservation.request.UpdateReservationRequest;
import com.turkcell.intro.web.dto.reservation.response.CreatedReservationResponse;
import com.turkcell.intro.web.dto.reservation.response.GetAllReservationResponse;
import com.turkcell.intro.web.dto.reservation.response.GetByIdReservationResponse;
import com.turkcell.intro.web.entity.Book;
import com.turkcell.intro.web.entity.Member;
import com.turkcell.intro.web.entity.Reservation;
import com.turkcell.intro.web.enums.ReservationStatus;
import com.turkcell.intro.web.mapper.ReservationMapper;
import com.turkcell.intro.web.repository.BookRepository;
import com.turkcell.intro.web.repository.MemberRepository;
import com.turkcell.intro.web.repository.ReservationRepository;
import com.turkcell.intro.web.rules.BookBusinessRules;
import com.turkcell.intro.web.rules.MemberBusinessRules;
import com.turkcell.intro.web.rules.ReservationBusinessRules;
import com.turkcell.intro.web.rules.FineBusinessRules;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import com.turkcell.intro.web.core.exception.type.BusinessException;

import java.util.List;

/**
 * Service layer for managing {@link Reservation} entities.
 */
@Service
@Validated
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final MemberRepository memberRepository;
    private final BookRepository bookRepository;
    private final ReservationBusinessRules reservationBusinessRules;
    private final MemberBusinessRules memberBusinessRules;
    private final BookBusinessRules bookBusinessRules;
    private final FineBusinessRules fineBusinessRules;
    private final ReservationMapper reservationMapper;

    public ReservationService(ReservationRepository reservationRepository,
                              MemberRepository memberRepository,
                              BookRepository bookRepository,
                              ReservationBusinessRules reservationBusinessRules,
                              MemberBusinessRules memberBusinessRules,
                              BookBusinessRules bookBusinessRules,
                              FineBusinessRules fineBusinessRules,
                              ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.memberRepository = memberRepository;
        this.bookRepository = bookRepository;
        this.reservationBusinessRules = reservationBusinessRules;
        this.memberBusinessRules = memberBusinessRules;
        this.bookBusinessRules = bookBusinessRules;
        this.fineBusinessRules = fineBusinessRules;
        this.reservationMapper = reservationMapper;
    }

    /**
     * Cancels an active reservation by its ID.
     *
     * @param reservationId the unique identifier of the reservation
     */
    public void cancelReservation(int reservationId) {
        // Rezervasyonun aktif olması kuralı
        reservationBusinessRules.reservationMustBeActive(reservationId);

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new BusinessException("Rezervasyon " + reservationId + " bulunamadı!"));

        reservation.setStatus(ReservationStatus.CANCELLED);
        reservationRepository.save(reservation);
    }

    /**
     * Fulfills the next active reservation for a book when stock is replenished or a loan is returned.
     *
     * @param bookId the unique identifier of the book
     */
    public void fulfillNextReservation(int bookId) {
        // Kitap mevcut mu?
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BusinessException("Kitap bulunamadı!"));

        // Kitap aktif mi?
        bookBusinessRules.inactiveBookCannotBeReserved(book);

        // 2. Kitap stok gelir/ödünç iade olursa ilk ACTIVE rezervasyona 24 saat pickup (expireAt) atanır.
        reservationBusinessRules.assignPickupWindowToFirstActiveReservation(book);

        // 4. expireAt geçerse rezervasyon CANCELLED olur, sıradaki rezervasyona geçilir.
        reservationBusinessRules.checkAndCancelExpiredReservations(book);
    }

    /**
     * Creates a new reservation for a book.
     *
     * @param createReservationRequest the request containing reservation details
     * @return a {@link CreatedReservationResponse} with details of the created reservation
     */
    public CreatedReservationResponse add(@Valid CreateReservationRequest createReservationRequest) {
        Member member = memberBusinessRules.memberShouldExistWithGivenId(createReservationRequest.getMemberId());

        // Üye banlı mı
        memberBusinessRules.bannedMemberCannotBorrowOrReserve(member);

        // Üyenin açık cezası var mı?
        fineBusinessRules.memberMustNotHaveUnpaidFines(member);

        // Kitap mevcut mu?
        Book book = bookRepository.findById(createReservationRequest.getBookId())
                .orElseThrow(() -> new BusinessException("Kitap bulunamadı!"));

        // Kitap rezerve edilebilir mi?
        bookBusinessRules.inactiveBookCannotBeReserved(book);

        // availableCopies > 0 ise rezervasyon açılabilir
        reservationBusinessRules.bookMustHaveAvailableCopies(book);

        // Üyenin aynı kitap için aktif rezervasyonu birden fazla olamaz
        reservationBusinessRules.memberCannotHaveMultipleActiveReservationsForMemberBook(member, book);

        Reservation reservation = reservationMapper.createReservationRequestToReservation(createReservationRequest);
        reservation.setMember(member);
        reservation.setBook(book);
        reservation.setStatus(ReservationStatus.ACTIVE);
        reservation = reservationRepository.save(reservation);

        return reservationMapper.reservationToCreatedReservationResponse(reservation);
    }

    /**
     * Updates an existing reservation.
     *
     * @param updateReservationRequest the request containing updated reservation details
     */
    public void update(@Valid UpdateReservationRequest updateReservationRequest) {
        Reservation reservation = reservationRepository.findById(updateReservationRequest.getReservationId())
                .orElseThrow(() -> new BusinessException("Rezervasyon " + updateReservationRequest.getReservationId() + " bulunamadı!"));

        reservation.setExpireAt(updateReservationRequest.getExpireAt());
        reservation.setStatus(updateReservationRequest.getStatus());

        Member member = memberBusinessRules.memberShouldExistWithGivenId(updateReservationRequest.getMemberId());
        // Üye banlı mı
        memberBusinessRules.bannedMemberCannotBorrowOrReserve(member);
        reservation.setMember(member);

        reservationRepository.save(reservation);
    }

    /**
     * Retrieves a reservation by its ID.
     *
     * @param id the unique identifier of the reservation
     * @return a {@link GetByIdReservationResponse} with details of the found reservation
     */
    public GetByIdReservationResponse getById(int id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Rezervasyon " + id + " bulunamadı!"));

        return reservationMapper.reservationToGetByIdReservationResponse(reservation);
    }

    /**
     * Retrieves all reservations in the system.
     *
     * @return a list of {@link GetAllReservationResponse} objects representing all reservations
     */
    public List<GetAllReservationResponse> getAll() {
        List<Reservation> reservationList = reservationRepository.findAllWithMember();

        // Debug: Check if members are loaded
        for (Reservation reservation : reservationList) {
            System.out.println("Reservation ID: " + reservation.getReservationId());
            if (reservation.getMember() != null) {
                System.out.println("Member loaded: " + reservation.getMember().getFirstName() + " " + reservation.getMember().getLastName());
            } else {
                System.out.println("Member is null for reservation ID: " + reservation.getReservationId());
            }

            if (reservation.getBook() != null) {
                System.out.println("Book loaded: " + reservation.getBook().getTitle());
            } else {
                System.out.println("Book is null for reservation ID: " + reservation.getReservationId());
            }
        }

        List<GetAllReservationResponse> responseList = reservationMapper.reservationListToGetAllReservationResponseList(reservationList);

        // Debug: Check the mapped responses
        for (GetAllReservationResponse response : responseList) {
            System.out.println("Mapped reservation ID: " + response.getReservationId());
            System.out.println("Mapped memberName: " + response.getMemberName());
        }

        return responseList;
    }

    /**
     * Deletes a reservation by its ID.
     *
     * @param id the unique identifier of the reservation to delete
     */
    public void delete(int id) {
        reservationRepository.deleteById(id);
    }
}