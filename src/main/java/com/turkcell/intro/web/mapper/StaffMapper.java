package com.turkcell.intro.web.mapper;

import com.turkcell.intro.web.dto.staff.request.CreateStaffRequest;
import com.turkcell.intro.web.dto.staff.response.CreatedStaffResponse;
import com.turkcell.intro.web.dto.staff.response.GetAllStaffResponse;
import com.turkcell.intro.web.dto.staff.response.GetByIdStaffResponse;
import com.turkcell.intro.web.entity.Staff;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * Personel nesne eşleme katmanı
 */
@Mapper(componentModel = "spring")
public interface StaffMapper {
    /**
     * Tek örnek
     */
    StaffMapper INSTANCE = Mappers.getMapper(StaffMapper.class);

    /**
     * Personel oluşturma isteğini personel varlığına eşleme
     */
    Staff createStaffRequestToStaff(CreateStaffRequest createStaffRequest);

    /**
     * Personel varlığını oluşturulan personel yanıtına eşleme
     */
    CreatedStaffResponse staffToCreatedStaffResponse(Staff staff);
    
    /**
     * Personel varlığını kimliğe göre personel yanıtına eşleme
     */
    GetByIdStaffResponse staffToGetByIdStaffResponse(Staff staff);
    
    /**
     * Personel listesini tüm personeller yanıt listesine eşleme
     */
    List<GetAllStaffResponse> staffListToGetAllStaffResponseList(List<Staff> staffList);
}