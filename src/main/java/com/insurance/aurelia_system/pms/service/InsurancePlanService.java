package com.insurance.aurelia_system.pms.service;

import com.insurance.aurelia_system.pms.dto.InsurancePlanResponseDto;
import com.insurance.aurelia_system.pms.entity.InsurancePlan;
import com.insurance.aurelia_system.pms.repository.InsurancePlanRepository;
import com.insurance.aurelia_system.pms.specification.InsurancePlanSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class InsurancePlanService {

    private final InsurancePlanRepository insurancePlanRepository;
    public InsurancePlanService(InsurancePlanRepository insurancePlanRepository) {
        this.insurancePlanRepository = insurancePlanRepository;
    }

    private InsurancePlanResponseDto mapToDto(InsurancePlan insurancePlan) {
        InsurancePlanResponseDto dto = new InsurancePlanResponseDto();
        dto.setCreatedAt(insurancePlan.getCreatedAt());
        dto.setPlanCode(insurancePlan.getPlanCode());
        dto.setPlanId(insurancePlan.getPlanId());
        dto.setPlanStatus(insurancePlan.getPlanStatus());
        dto.setPlanType(insurancePlan.getPlanType());
        dto.setUpdatedAt(insurancePlan.getUpdatedAt());
        return dto;
    }

    public Page<InsurancePlanResponseDto> searchInsurancePlans(
            String planCode,
            String planType,
            String planStatus,
            LocalDateTime createdAt,
            LocalDateTime createdAtFrom,
            LocalDateTime createdAtTo,
            LocalDateTime updatedAt,
            LocalDateTime updatedAtFrom,
            LocalDateTime updatedAtTo,
            Pageable pageable
    ){
        Specification<InsurancePlan> specification = (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();

        if(planCode != null && !planCode.isEmpty()) {
            specification = specification.and(InsurancePlanSpecification.hasPlanCode(planCode));
        }
        if(planType != null && !planType.isEmpty()) {
            specification =  specification.and(InsurancePlanSpecification.hasPlanType(planType));
        }
        if(planStatus != null && !planStatus.isEmpty()) {
            specification = specification.and(InsurancePlanSpecification.hasPlanStatus(planStatus));
        }
        if(createdAt != null){
            specification = specification.and(InsurancePlanSpecification.hasCreatedAt(createdAt));
        }
        if(createdAtFrom != null){
            specification = specification.and(InsurancePlanSpecification.hasCreatedAtFrom(createdAtFrom));
        }
        if(createdAtTo != null){
            specification = specification.and(InsurancePlanSpecification.hasCreatedAtTo(createdAtTo));
        }
        if(updatedAt != null){
            specification = specification.and(InsurancePlanSpecification.hasUpdatedAt(updatedAt));
        }
        if(updatedAtFrom != null){
            specification =  specification.and(InsurancePlanSpecification.hasUpdatedAtFrom(updatedAtFrom));
        }
        if(updatedAtTo != null){
            specification = specification.and(InsurancePlanSpecification.hasUpdatedAtTo(updatedAtTo));
        }
        return insurancePlanRepository.findAll(specification, pageable).map(this::mapToDto);
    }
}
