package com.turkcell.intro.web.controller;

import com.turkcell.intro.web.dto.staff.request.CreateStaffRequest;
import com.turkcell.intro.web.dto.staff.request.UpdateStaffRequest;
import com.turkcell.intro.web.dto.staff.response.CreatedStaffResponse;
import com.turkcell.intro.web.dto.staff.response.GetAllStaffResponse;
import com.turkcell.intro.web.dto.staff.response.GetByIdStaffResponse;
import com.turkcell.intro.web.service.StaffService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Personel kontrol katmanı
 */
@RestController
@RequestMapping("/api/v1/staffs")
public class StaffController {
    private final StaffService staffService;

    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }

    /**
     * Personel ekleme işlemi
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreatedStaffResponse add(@Valid @RequestBody CreateStaffRequest request) {
        return staffService.add(request);
    }

    /**
     * Personel güncelleme işlemi
     */
    @PutMapping
    public void update(@Valid @RequestBody UpdateStaffRequest request) {
        staffService.update(request);
    }

    /**
     * Kimliğe göre personel getirme işlemi
     */
    @GetMapping("{id}")
    public GetByIdStaffResponse getById(@PathVariable int id) {
        return staffService.getById(id);
    }

    /**
     * Tüm personelleri getirme işlemi
     */
    @GetMapping
    public List<GetAllStaffResponse> getAll() {
        return staffService.getAll();
    }

    /**
     * Personel silme işlemi
     */
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        staffService.delete(id);
    }
}