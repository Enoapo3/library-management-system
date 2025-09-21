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
    private final FineBusinessRules fineBusinessRules;
    private final FineMapper fineMapper;

    public FineService(FineRepository fineRepository,
                       MemberRepository memberRepository,
                       StaffRepository staffRepository,
                       MemberBusinessRules memberBusinessRules,
                       StaffBusinessRules staffBusinessRules,
                       FineBusinessRules fineBusinessRules) {
        this.fineRepository = fineRepository;
        this.memberRepository = memberRepository;
        this.staffRepository = staffRepository;
        this.memberBusinessRules = memberBusinessRules;
        this.staffBusinessRules = staffBusinessRules;
        this.fineBusinessRules = fineBusinessRules;
        this.fineMapper = FineMapper.INSTANCE;
    }

    /**
     * Ceza ekleme işlemi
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
     * Ceza güncelleme işlemi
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
     * Kimliğe göre ceza getirme işlemi
     */
    public GetByIdFineResponse getById(int id) {
        Fine fine = fineRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Ceza " + id + " bulunamadı!"));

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
     * Üyeye ait cezaları getirme işlemi
     */
    public List<GetAllFineResponse> getFinesByMemberId(int memberId) {
        List<Fine> fineList = fineRepository.findByMemberId(memberId);
        return fineMapper.fineListToGetAllFineResponseList(fineList);
    }
    
    /**
     * Ceza ödeme işlemi
     */
    public void payFine(int fineId) {
        Fine fine = fineRepository.findById(fineId)
                .orElseThrow(() -> new BusinessException("Ceza " + fineId + " bulunamadı!"));
        
        fine.setPaid(true);
        fineRepository.save(fine);
    }
    
    /**
     * Sabit ceza miktarı ile ceza oluşturma (LOST/DAMAGE durumları için)
     * 
     * @param memberId Üye kimliği
     * @param fixedAmount Sabit ceza miktarı (örn: kitap bedeli + işlem ücreti)
     * @param description Ceza açıklaması
     * @return Oluşturulan ceza bilgileri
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
     * Üyenin ödenmemiş cezası olup olmadığını kontrol eder
     * 
     * @param memberId Üye kimliği
     * @return true eğer ödenmemiş ceza varsa, aksi halde false
     */
    public boolean hasUnpaidFines(int memberId) {
        Member member = memberBusinessRules.memberShouldExistWithGivenId(memberId);
        return fineBusinessRules.hasUnpaidFines(member);
    }
}