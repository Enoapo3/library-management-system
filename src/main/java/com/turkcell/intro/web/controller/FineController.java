package com.turkcell.intro.web.controller;

import com.turkcell.intro.web.dto.fine.request.CreateFineRequest;
import com.turkcell.intro.web.dto.fine.request.UpdateFineRequest;
import com.turkcell.intro.web.dto.fine.response.CreatedFineResponse;
import com.turkcell.intro.web.dto.fine.response.GetAllFineResponse;
import com.turkcell.intro.web.dto.fine.response.GetByIdFineResponse;
import com.turkcell.intro.web.service.FineService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Ceza kontrol katmanı
 */
@RestController
@RequestMapping("/api/v1/fines")
public class FineController {
    private final FineService fineService;

    public FineController(FineService fineService) {
        this.fineService = fineService;
    }

    /**
     * Üyeye ait cezaları getirme işlemi
     */
    @GetMapping("/members/{memberId}")
    public List<GetAllFineResponse> getFinesByMemberId(@PathVariable int memberId) {
        return fineService.getFinesByMemberId(memberId);
    }

    /**
     * Ceza ödeme işlemi
     */
    @PostMapping("/{id}/pay")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void payFine(@PathVariable int id) {
        fineService.payFine(id);
    }

    /**
     * Ceza ekleme işlemi
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreatedFineResponse add(@Valid @RequestBody CreateFineRequest request) {
        return fineService.add(request);
    }

    /**
     * Ceza güncelleme işlemi
     */
    @PutMapping
    public void update(@Valid @RequestBody UpdateFineRequest request) {
        fineService.update(request);
    }

    /**
     * Kimliğe göre ceza getirme işlemi
     */
    @GetMapping("{id}")
    public GetByIdFineResponse getById(@PathVariable int id) {
        return fineService.getById(id);
    }

    /**
     * Tüm cezaları getirme işlemi
     */
    @GetMapping
    public List<GetAllFineResponse> getAll() {
        return fineService.getAll();
    }

    /**
     * Ceza silme işlemi
     */
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        fineService.delete(id);
    }
}