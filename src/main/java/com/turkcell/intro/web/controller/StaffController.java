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

@RestController
@RequestMapping("/api/v1/staffs")
public class StaffController {
    private final StaffService staffService;

    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }

    /**
     * Creates a new staff member.
     *
     * @param request the staff creation request containing staff details (validated)
     * @return the response containing details of the created staff
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreatedStaffResponse add(@Valid @RequestBody CreateStaffRequest request) {
        return staffService.add(request);
    }

    /**
     * Updates an existing staff member.
     *
     * @param request the update request containing the staff ID and new details (validated)
     */
    @PutMapping
    public void update(@Valid @RequestBody UpdateStaffRequest request) {
        staffService.update(request);
    }

    /**
     * Retrieves a staff member by its unique identifier.
     *
     * @param id the unique identifier of the staff
     * @return the response containing staff details
     */
    @GetMapping("{id}")
    public GetByIdStaffResponse getById(@PathVariable int id) {
        return staffService.getById(id);
    }

    /**
     * Retrieves all staff members.
     *
     * @return a list of responses containing details of all staff members
     */
    @GetMapping
    public List<GetAllStaffResponse> getAll() {
        return staffService.getAll();
    }

    /**
     * Deletes a staff member by its unique identifier.
     *
     * @param id the unique identifier of the staff to delete
     */
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        staffService.delete(id);
    }
}