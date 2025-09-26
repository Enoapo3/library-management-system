package com.turkcell.intro.web.service;

import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.dto.fine.request.CreateFineRequest;
import com.turkcell.intro.web.dto.fine.request.UpdateFineRequest;
import com.turkcell.intro.web.dto.fine.response.CreatedFineResponse;
import com.turkcell.intro.web.dto.fine.response.GetAllFineResponse;
import com.turkcell.intro.web.dto.fine.response.GetByIdFineResponse;
import com.turkcell.intro.web.entity.Fine;
import com.turkcell.intro.web.entity.Member;
import com.turkcell.intro.web.entity.Staff;
import com.turkcell.intro.web.mapper.FineMapper;
import com.turkcell.intro.web.repository.FineRepository;
import com.turkcell.intro.web.repository.MemberRepository;
import com.turkcell.intro.web.repository.StaffRepository;
import com.turkcell.intro.web.rules.FineBusinessRules;
import com.turkcell.intro.web.rules.MemberBusinessRules;
import com.turkcell.intro.web.rules.StaffBusinessRules;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

/**
 * Service layer for managing {@link Fine} entities.
 */
@Service
@Validated
public class FineService {
    private final FineRepository fineRepository;
    private final MemberRepository memberRepository;
    private final StaffRepository staffRepository;
    private final MemberBusinessRules memberBusinessRules;
    private final StaffBusinessRules staffBusinessRules;
    private final FineBusinessRules fineBusinessRules;
    private final FineMapper fineMapper;

    public FineService(FineRepository fineRepository,
                       MemberRepository memberRepository,
                       StaffRepository staffRepository,
                       MemberBusinessRules memberBusinessRules,
                       StaffBusinessRules staffBusinessRules,
                       FineBusinessRules fineBusinessRules,
                       FineMapper fineMapper) {
        this.fineRepository = fineRepository;
        this.memberRepository = memberRepository;
        this.staffRepository = staffRepository;
        this.memberBusinessRules = memberBusinessRules;
        this.staffBusinessRules = staffBusinessRules;
        this.fineBusinessRules = fineBusinessRules;
        this.fineMapper = fineMapper;
    }

    /**
     * Creates a new fine for a member.
     *
     * @param createFineRequest the request containing fine details
     * @return a {@link CreatedFineResponse} with details of the created fine
     */
    public CreatedFineResponse add(@Valid CreateFineRequest createFineRequest) {
        Member member = memberBusinessRules.memberShouldExistWithGivenId(createFineRequest.getMemberId());
        
        Staff staff = staffRepository.findAll().stream().findFirst()
                .orElseThrow(() -> new BusinessException("Personel bulunamadı!"));

        Fine fine = fineMapper.createFineRequestToFine(createFineRequest);
        fine.setMember(member);
        fine.setStaff(staff);
        fine = fineRepository.save(fine);

        return fineMapper.fineToCreatedFineResponse(fine);
    }

    /**
     * Updates an existing fine.
     *
     * @param updateFineRequest the request containing updated fine details
     */
    public void update(@Valid UpdateFineRequest updateFineRequest) {
        Fine fine = fineRepository.findById(updateFineRequest.getId())
                .orElseThrow(() -> new BusinessException("Ceza " + updateFineRequest.getId() + " bulunamadı!"));

        boolean wasPaid = fine.isPaid();
        fine.setAmount(updateFineRequest.getAmount());
        fine.setPaid(updateFineRequest.isPaid());
        
        Member member = memberBusinessRules.memberShouldExistWithGivenId(updateFineRequest.getMemberId());
        fine.setMember(member);
        
        Staff staff = staffRepository.findAll().stream().findFirst()
                .orElseThrow(() -> new BusinessException("Personel bulunamadı!"));
        fine.setStaff(staff);
        
        fineRepository.save(fine);
    }

    /**
     * Retrieves a fine by its ID.
     *
     * @param id the unique identifier of the fine
     * @return a {@link GetByIdFineResponse} containing details of the found fine
     */
    public GetByIdFineResponse getById(int id) {
        Fine fine = fineRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Ceza " + id + " bulunamadı!"));

        return fineMapper.fineToGetByIdFineResponse(fine);
    }

    /**
     * Retrieves all fines in the system.
     *
     * @return a list of {@link GetAllFineResponse} objects representing all fines
     */
    public List<GetAllFineResponse> getAll() {
        List<Fine> fineList = fineRepository.findAll();
        return fineMapper.fineListToGetAllFineResponseList(fineList);
    }

    /**
     * Deletes a fine by its ID.
     *
     * @param id the unique identifier of the fine to delete
     */
    public void delete(int id) {
        fineRepository.deleteById(id);
    }

    /**
     * Retrieves all fines belonging to a specific member.
     *
     * @param memberId the unique identifier of the member
     * @return a list of {@link GetAllFineResponse} objects for the given member
     */
    public List<GetAllFineResponse> getFinesByMemberId(int memberId) {
        List<Fine> fineList = fineRepository.findByMemberId(memberId);
        return fineMapper.fineListToGetAllFineResponseList(fineList);
    }

    /**
     * Marks a fine as paid.
     *
     * @param fineId the unique identifier of the fine
     */
    public void payFine(int fineId) {
        Fine fine = fineRepository.findById(fineId)
                .orElseThrow(() -> new BusinessException("Ceza " + fineId + " bulunamadı!"));
        
        fine.setPaid(true);
        fineRepository.save(fine);
    }

    /**
     * Creates a fine with a fixed amount (e.g., for lost or damaged books).
     *
     * @param memberId the unique identifier of the member
     * @param fixedAmount the fixed fine amount (must be positive)
     * @param description an optional description of the fine (e.g., reason)
     * @return a {@link CreatedFineResponse} with details of the created fine
     */
    public CreatedFineResponse createFixedFine(int memberId, double fixedAmount, String description) {
        // Üye kontrolü
        Member member = memberBusinessRules.memberShouldExistWithGivenId(memberId);
        
        // Ceza miktarı pozitif olmalı
        fineBusinessRules.fineAmountMustBePositive(fixedAmount);
        
        // Personel bulma (ilk personeli al)
        Staff staff = staffRepository.findAll().stream().findFirst()
                .orElseThrow(() -> new BusinessException("Personel bulunamadı!"));

        // Ceza oluşturma
        Fine fine = new Fine();
        fine.setAmount(fixedAmount);
        fine.setPaid(false);
        fine.setMember(member);
        fine.setStaff(staff);
        
        // Açıklama alanı eklemek için ileride genişletilebilir
        
        fine = fineRepository.save(fine);

        return fineMapper.fineToCreatedFineResponse(fine);
    }

    /**
     * Checks whether a member has unpaid fines.
     *
     * @param memberId the unique identifier of the member
     * @return {@code true} if the member has unpaid fines, otherwise {@code false}
     */
    public boolean hasUnpaidFines(int memberId) {
        Member member = memberBusinessRules.memberShouldExistWithGivenId(memberId);
        return fineBusinessRules.hasUnpaidFines(member);
    }
}