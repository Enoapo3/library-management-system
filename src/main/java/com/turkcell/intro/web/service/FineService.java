package com.turkcell.intro.web.service;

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
import com.turkcell.intro.web.rules.MemberBusinessRules;
import com.turkcell.intro.web.rules.StaffBusinessRules;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.webjars.NotFoundException;

import java.util.List;

/**
 * Ceza servis katmanı
 */
@Service
@Validated
public class FineService {
    private final FineRepository fineRepository;
    private final MemberRepository memberRepository;
    private final StaffRepository staffRepository;
    private final MemberBusinessRules memberBusinessRules;
    private final StaffBusinessRules staffBusinessRules;
    private final FineMapper fineMapper;

    public FineService(FineRepository fineRepository,
                       MemberRepository memberRepository,
                       StaffRepository staffRepository,
                       MemberBusinessRules memberBusinessRules,
                       StaffBusinessRules staffBusinessRules) {
        this.fineRepository = fineRepository;
        this.memberRepository = memberRepository;
        this.staffRepository = staffRepository;
        this.memberBusinessRules = memberBusinessRules;
        this.staffBusinessRules = staffBusinessRules;
        this.fineMapper = FineMapper.INSTANCE;
    }

    /**
     * Ceza ekleme işlemi
     */
    public CreatedFineResponse add(@Valid CreateFineRequest createFineRequest) {
        Member member = memberBusinessRules.memberShouldExistWithGivenId(createFineRequest.getMemberId());
        

        Staff staff = staffRepository.findAll().stream().findFirst()
                .orElseThrow(() -> new NotFoundException("Personel bulunamadı!"));

        Fine fine = fineMapper.createFineRequestToFine(createFineRequest);
        fine.setMember(member);
        fine.setStaff(staff);
        fine = fineRepository.save(fine);

        return fineMapper.fineToCreatedFineResponse(fine);
    }

    /**
     * Ceza güncelleme işlemi
     */
    public void update(@Valid UpdateFineRequest updateFineRequest) {
        Fine fine = fineRepository.findById(updateFineRequest.getId())
                .orElseThrow(() -> new NotFoundException("Ceza " + updateFineRequest.getId() + " bulunamadı!"));

        boolean wasPaid = fine.isPaid();
        fine.setAmount(updateFineRequest.getAmount());
        fine.setPaid(updateFineRequest.isPaid());
        
        Member member = memberBusinessRules.memberShouldExistWithGivenId(updateFineRequest.getMemberId());
        fine.setMember(member);
        

        Staff staff = staffRepository.findAll().stream().findFirst()
                .orElseThrow(() -> new NotFoundException("Personel bulunamadı!"));
        fine.setStaff(staff);
        
        fineRepository.save(fine);
    }

    /**
     * Kimliğe göre ceza getirme işlemi
     */
    public GetByIdFineResponse getById(int id) {
        Fine fine = fineRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ceza " + id + " bulunamadı!"));

        return fineMapper.fineToGetByIdFineResponse(fine);
    }

    /**
     * Tüm cezaları getirme işlemi
     */
    public List<GetAllFineResponse> getAll() {
        List<Fine> fineList = fineRepository.findAll();
        return fineMapper.fineListToGetAllFineResponseList(fineList);
    }

    /**
     * Ceza silme işlemi
     */
    public void delete(int id) {
        fineRepository.deleteById(id);
    }
    
    /**
     * Ceza ödeme işlemi
     */
    public void payFine(int fineId) {
        Fine fine = fineRepository.findById(fineId)
                .orElseThrow(() -> new NotFoundException("Ceza " + fineId + " bulunamadı!"));
        
        fine.setPaid(true);
        fineRepository.save(fine);
    }
}