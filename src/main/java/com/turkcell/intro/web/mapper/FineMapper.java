package com.turkcell.intro.web.mapper;

import com.turkcell.intro.web.dto.fine.request.CreateFineRequest;
import com.turkcell.intro.web.dto.fine.response.CreatedFineResponse;
import com.turkcell.intro.web.dto.fine.response.GetAllFineResponse;
import com.turkcell.intro.web.dto.fine.response.GetByIdFineResponse;
import com.turkcell.intro.web.entity.Fine;
import com.turkcell.intro.web.entity.Member;
import com.turkcell.intro.web.entity.Staff;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

/**
 * Ceza nesne eşleme katmanı
 */
@Mapper(componentModel = "spring")
public interface FineMapper {
    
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
    @Mapping(target = "memberName", source = "fine", qualifiedByName = "getMemberFullName")
    @Mapping(target = "staffName", source = "fine", qualifiedByName = "getStaffFullName")
    CreatedFineResponse fineToCreatedFineResponse(Fine fine);
    
    /**
     * Ceza varlığını kimliğe göre ceza yanıtına eşleme
     */
    @Mapping(target = "memberName", source = "fine", qualifiedByName = "getMemberFullName")
    @Mapping(target = "staffName", source = "fine", qualifiedByName = "getStaffFullName")
    GetByIdFineResponse fineToGetByIdFineResponse(Fine fine);
    
    /**
     * Ceza listesini tüm cezalar yanıt listesine eşleme
     */
    @Mapping(target = "memberName", source = "fine", qualifiedByName = "getMemberFullName")
    @Mapping(target = "staffName", source = "fine", qualifiedByName = "getStaffFullName")
    GetAllFineResponse fineToGetAllFineResponse(Fine fine);
    
    List<GetAllFineResponse> fineListToGetAllFineResponseList(List<Fine> fineList);
    
    /**
     * Üye adını ve soyadını birleştir
     */
    @Named("getMemberFullName")
    default String getMemberFullName(Fine fine) {
        if (fine.getMember() == null) {
            return "";
        }
        Member member = fine.getMember();
        String firstName = member.getFirstName() != null ? member.getFirstName() : "";
        String lastName = member.getLastName() != null ? member.getLastName() : "";
        return firstName + " " + lastName;
    }
    
    /**
     * Personel adını ve soyadını birleştir
     */
    @Named("getStaffFullName")
    default String getStaffFullName(Fine fine) {
        if (fine.getStaff() == null) {
            return "";
        }
        Staff staff = fine.getStaff();
        String firstName = staff.getFirstName() != null ? staff.getFirstName() : "";
        String lastName = staff.getLastName() != null ? staff.getLastName() : "";
        return firstName + " " + lastName;
    }
}