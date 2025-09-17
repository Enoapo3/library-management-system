package com.turkcell.intro.web.mapper;

import com.turkcell.intro.web.dto.fine.request.CreateFineRequest;
import com.turkcell.intro.web.dto.fine.response.CreatedFineResponse;
import com.turkcell.intro.web.dto.fine.response.GetAllFineResponse;
import com.turkcell.intro.web.dto.fine.response.GetByIdFineResponse;
import com.turkcell.intro.web.entity.Fine;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * Ceza nesne eşleme katmanı
 */
@Mapper(componentModel = "spring")
public interface FineMapper {
    /**
     * Tek örnek
     */
    FineMapper INSTANCE = Mappers.getMapper(FineMapper.class);

    /**
     * Ceza oluşturma isteğini ceza varlığına eşleme
     */
    @Mapping(target = "member", ignore = true)
    @Mapping(target = "staff", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "paid", constant = "false")
    Fine createFineRequestToFine(CreateFineRequest createFineRequest);

    /**
     * Ceza varlığını oluşturulan ceza yanıtına eşleme
     */
    @Mapping(target = "memberName", expression = "java(fine.getMember().getFirstName() + \" \" + fine.getMember().getLastName())")
    @Mapping(target = "staffName", expression = "java(fine.getStaff().getFirstName() + \" \" + fine.getStaff().getLastName())")
    CreatedFineResponse fineToCreatedFineResponse(Fine fine);
    
    /**
     * Ceza varlığını kimliğe göre ceza yanıtına eşleme
     */
    @Mapping(target = "memberName", expression = "java(fine.getMember().getFirstName() + \" \" + fine.getMember().getLastName())")
    @Mapping(target = "staffName", expression = "java(fine.getStaff().getFirstName() + \" \" + fine.getStaff().getLastName())")
    GetByIdFineResponse fineToGetByIdFineResponse(Fine fine);
    
    /**
     * Ceza listesini tüm cezalar yanıt listesine eşleme
     */
    @Mapping(target = "memberName", expression = "java(fine.getMember().getFirstName() + \" \" + fine.getMember().getLastName())")
    @Mapping(target = "staffName", expression = "java(fine.getStaff().getFirstName() + \" \" + fine.getStaff().getLastName())")
    List<GetAllFineResponse> fineListToGetAllFineResponseList(List<Fine> fineList);
}