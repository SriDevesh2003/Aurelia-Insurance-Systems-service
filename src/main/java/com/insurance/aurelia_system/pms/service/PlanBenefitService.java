package com.insurance.aurelia_system.pms.service;

import com.insurance.aurelia_system.pms.dto.PlanBenefitResponseDto;
import com.insurance.aurelia_system.pms.entity.PlanBenefit;
import com.insurance.aurelia_system.pms.repository.PlanBenefitRepository;
import com.insurance.aurelia_system.pms.specification.PlanBenefitSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PlanBenefitService {

    private final PlanBenefitRepository planBenefitRepository;
    public PlanBenefitService(PlanBenefitRepository planBenefitRepository) {
        this.planBenefitRepository = planBenefitRepository;
    }

    private PlanBenefitResponseDto mapToDto(PlanBenefit planBenefit) {

        PlanBenefitResponseDto dto = new PlanBenefitResponseDto();
        dto.setBenefitCode(planBenefit.getBenefitCode());
        dto.setBenefitId(planBenefit.getBenefitId());
        dto.setBenefitName(planBenefit.getBenefitName());
        dto.setCoverageLimit(planBenefit.getCoverageLimit());
        dto.setCreatedAt(planBenefit.getCreatedAt());
        dto.setPlanId(planBenefit.getPlanId());

        return dto;
    }

    public Page<PlanBenefitResponseDto> searchPlanBenefits(
            UUID planId,
            String benefitCode,
            String benefitName,
            LocalDateTime createdAtFrom,
            LocalDateTime createdAtTo,
            Pageable pageable) {

        Specification<PlanBenefit> specification = (root, query, cb) -> cb.conjunction();
        if (planId != null) {
            specification = specification.and(PlanBenefitSpecification.hasPlanId(planId));
        }
        if (benefitCode != null &&  !benefitCode.isBlank()) {
            specification = specification.and(PlanBenefitSpecification.hasBenefitCode(benefitCode));
        }
        if(benefitName != null && !benefitName.isBlank()) {
            specification = specification.and(PlanBenefitSpecification.hasBenefitName(benefitName));
        }
        if(createdAtFrom != null){
            specification = specification.and(PlanBenefitSpecification.hasCreatedAtFrom(createdAtFrom));
        }
        if(createdAtTo != null){
            specification = specification.and(PlanBenefitSpecification.hasCreatedAtTo(createdAtTo));
        }

        return planBenefitRepository.findAll(specification, pageable).map(this::mapToDto);
    }
}
