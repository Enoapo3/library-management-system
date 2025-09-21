package com.turkcell.intro.web.service;

import com.turkcell.intro.web.dto.staff.request.CreateStaffRequest;
import com.turkcell.intro.web.dto.staff.request.UpdateStaffRequest;
import com.turkcell.intro.web.dto.staff.response.CreatedStaffResponse;
import com.turkcell.intro.web.dto.staff.response.GetAllStaffResponse;
import com.turkcell.intro.web.dto.staff.response.GetByIdStaffResponse;
import com.turkcell.intro.web.entity.Staff;
import com.turkcell.intro.web.mapper.StaffMapper;
import com.turkcell.intro.web.repository.StaffRepository;
import com.turkcell.intro.web.rules.StaffBusinessRules;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import com.turkcell.intro.web.core.exception.type.BusinessException;


import java.util.List;

/**
 * Personel servis katmanı
 */
@Service
@Validated
public class StaffService {
    private final StaffRepository staffRepository;
    private final StaffBusinessRules staffBusinessRules;
    private final StaffMapper staffMapper;

    public StaffService(StaffRepository staffRepository,
                        StaffBusinessRules staffBusinessRules) {
        this.staffRepository = staffRepository;
        this.staffBusinessRules = staffBusinessRules;
        this.staffMapper = StaffMapper.INSTANCE;
    }

    /**
     * Personel ekleme işlemi
     */
    public CreatedStaffResponse add(@Valid CreateStaffRequest createStaffRequest) {
        staffBusinessRules.staffMustNotExistWithSameName(
                createStaffRequest.getFirstName(), 
                createStaffRequest.getLastName());

        Staff staff = staffMapper.createStaffRequestToStaff(createStaffRequest);
        staff = staffRepository.save(staff);

        return staffMapper.staffToCreatedStaffResponse(staff);
    }

    /**
     * Personel güncelleme işlemi
     */
    public void update(@Valid UpdateStaffRequest updateStaffRequest) {
        Staff staff = staffRepository.findById(updateStaffRequest.getId())
                .orElseThrow(() -> new BusinessException("Personel " + updateStaffRequest.getId() + " bulunamadı!"));

        staff.setFirstName(updateStaffRequest.getFirstName());
        staff.setLastName(updateStaffRequest.getLastName());
        
        staffRepository.save(staff);
    }

    /**
     * Kimliğe göre personel getirme işlemi
     */
    public GetByIdStaffResponse getById(int id) {
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Personel " + id + " bulunamadı!"));

        return staffMapper.staffToGetByIdStaffResponse(staff);
    }

    /**
     * Tüm personelleri getirme işlemi
     */
    public List<GetAllStaffResponse> getAll() {
        List<Staff> staffList = staffRepository.findAll();
        return staffMapper.staffListToGetAllStaffResponseList(staffList);
    }

    /**
     * Personel silme işlemi
     */
    public void delete(int id) {
        staffRepository.deleteById(id);
    }
}