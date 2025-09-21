package com.turkcell.intro.web.mapper;

import com.turkcell.intro.web.dto.reservation.request.CreateReservationRequest;
import com.turkcell.intro.web.dto.reservation.response.CreatedReservationResponse;
import com.turkcell.intro.web.dto.reservation.response.GetAllReservationResponse;
import com.turkcell.intro.web.dto.reservation.response.GetByIdReservationResponse;
import com.turkcell.intro.web.entity.Reservation;
import com.turkcell.intro.web.enums.ReservationStatus;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Rezervasyon nesne eşleme katmanı
 */
@Component
@Mapper(componentModel = "spring")
public interface ReservationMapper {
    /**
     * Rezervasyon oluşturma isteğini rezervasyon varlığına eşleme
     */
    @Mapping(target = "member", ignore = true)
    @Mapping(target = "book", ignore = true)
    @Mapping(target = "reservationId", ignore = true)
    @Mapping(target = "status", constant = "ACTIVE")
    Reservation createReservationRequestToReservation(CreateReservationRequest createReservationRequest);

    /**
     * Rezervasyon varlığını oluşturulan rezervasyon yanıtına eşleme
     */
    @Mapping(target = "memberName", expression = "java(reservation.getMember() != null ? reservation.getMember().getFirstName() + \" \" + reservation.getMember().getLastName() : \"\")")
    CreatedReservationResponse reservationToCreatedReservationResponse(Reservation reservation);

    /**
     * Rezervasyon varlığını kimliğe göre rezervasyon yanıtına eşleme
     */
    @Mapping(target = "memberName", expression = "java(reservation.getMember() != null ? reservation.getMember().getFirstName() + \" \" + reservation.getMember().getLastName() : \"\")")
    GetByIdReservationResponse reservationToGetByIdReservationResponse(Reservation reservation);

    /**
     * Rezervasyon varlığını tüm rezervasyonlar yanıtına eşleme
     */
    @Mapping(target = "memberName", expression = "java(reservation.getMember() != null ? reservation.getMember().getFirstName() + \" \" + reservation.getMember().getLastName() : \"\")")
    GetAllReservationResponse reservationToGetAllReservationResponse(Reservation reservation);

    /**
     * Rezervasyon listesini tüm rezervasyonlar yanıt listesine eşleme
     */
    List<GetAllReservationResponse> reservationListToGetAllReservationResponseList(List<Reservation> reservationList);
}