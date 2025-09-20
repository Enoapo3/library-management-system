package com.turkcell.intro.web.service;

import com.turkcell.intro.web.dto.reservation.request.CreateReservationRequest;
import com.turkcell.intro.web.dto.reservation.request.UpdateReservationRequest;
import com.turkcell.intro.web.dto.reservation.response.CreatedReservationResponse;
import com.turkcell.intro.web.dto.reservation.response.GetAllReservationResponse;
import com.turkcell.intro.web.dto.reservation.response.GetByIdReservationResponse;
import com.turkcell.intro.web.entity.Member;
import com.turkcell.intro.web.entity.Reservation;
import com.turkcell.intro.web.mapper.ReservationMapper;
import com.turkcell.intro.web.repository.MemberRepository;
import com.turkcell.intro.web.repository.ReservationRepository;
import com.turkcell.intro.web.rules.MemberBusinessRules;
import com.turkcell.intro.web.rules.ReservationBusinessRules;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.webjars.NotFoundException;

import java.util.List;

/**
 * Rezervasyon servis katmanı
 */
@Service
@Validated
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final MemberRepository memberRepository;
    private final ReservationBusinessRules reservationBusinessRules;
    private final MemberBusinessRules memberBusinessRules;
    private final ReservationMapper reservationMapper;

    public ReservationService(ReservationRepository reservationRepository,
                              MemberRepository memberRepository,
                              ReservationBusinessRules reservationBusinessRules,
                              MemberBusinessRules memberBusinessRules) {
        this.reservationRepository = reservationRepository;
        this.memberRepository = memberRepository;
        this.reservationBusinessRules = reservationBusinessRules;
        this.memberBusinessRules = memberBusinessRules;
        this.reservationMapper = ReservationMapper.INSTANCE;
    }

    /**
     * Rezervasyon ekleme işlemi
     */
    public CreatedReservationResponse add(@Valid CreateReservationRequest createReservationRequest) {
        Member member = memberBusinessRules.memberShouldExistWithGivenId(createReservationRequest.getMemberId());
        
        // Üye banlı mı
        memberBusinessRules.bannedMemberCannotBorrowOrReserve(member);

        Reservation reservation = reservationMapper.createReservationRequestToReservation(createReservationRequest);
        reservation.setMember(member);
        reservation = reservationRepository.save(reservation);

        return reservationMapper.reservationToCreatedReservationResponse(reservation);
    }

    /**
     * Rezervasyon güncelleme işlemi
     */
    public void update(@Valid UpdateReservationRequest updateReservationRequest) {
        Reservation reservation = reservationRepository.findById(updateReservationRequest.getReservationId())
                .orElseThrow(() -> new NotFoundException("Rezervasyon " + updateReservationRequest.getReservationId() + " bulunamadı!"));

        reservation.setExpireAt(updateReservationRequest.getExpireAt());
        reservation.setActive(updateReservationRequest.isActive());
        
        Member member = memberBusinessRules.memberShouldExistWithGivenId(updateReservationRequest.getMemberId());
        // Üye banlı mı
        memberBusinessRules.bannedMemberCannotBorrowOrReserve(member);
        reservation.setMember(member);
        
        reservationRepository.save(reservation);
    }

    /**
     * Kimliğe göre rezervasyon getirme işlemi
     */
    public GetByIdReservationResponse getById(int id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Rezervasyon " + id + " bulunamadı!"));

        return reservationMapper.reservationToGetByIdReservationResponse(reservation);
    }

    /**
     * Tüm rezervasyonları getirme işlemi
     */
    public List<GetAllReservationResponse> getAll() {
        List<Reservation> reservationList = reservationRepository.findAll();
        return reservationMapper.reservationListToGetAllReservationResponseList(reservationList);
    }

    /**
     * Rezervasyon silme işlemi
     */
    public void delete(int id) {
        reservationRepository.deleteById(id);
    }
}