package com.insurance.aurelia_system.pms.service;

import com.insurance.aurelia_system.pms.dto.PolicyEndorsementResponseDto;
import com.insurance.aurelia_system.pms.entity.PolicyEndorsement;
import com.insurance.aurelia_system.pms.repository.PolicyEndorsementRepository;
import com.insurance.aurelia_system.pms.specification.PolicyEndorsementSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PolicyEndorsementService {

    private final PolicyEndorsementRepository policyEndorsementRepository;
    public PolicyEndorsementService(PolicyEndorsementRepository policyEndorsementRepository) {
        this.policyEndorsementRepository = policyEndorsementRepository;
    }

    private PolicyEndorsementResponseDto mapToDto(PolicyEndorsement policyEndorsement) {
        PolicyEndorsementResponseDto dto = new PolicyEndorsementResponseDto();
        dto.setPolicyId(policyEndorsement.getPolicyId());
        dto.setCreatedAt(policyEndorsement.getCreatedAt());
        dto.setEffectiveDate(policyEndorsement.getEffectiveDate());
        dto.setEndorsementId(policyEndorsement.getEndorsementId());
        dto.setEndorsementNumber(policyEndorsement.getEndorsementNumber());
        dto.setEndorsementType(policyEndorsement.getEndorsementType());
        dto.setEndorsementStatus(policyEndorsement.getEndorsementStatus());
        dto.setPreviousPremium(policyEndorsement.getPreviousPremium());
        dto.setPreviousSumInsured(policyEndorsement.getPreviousSumInsured());
        dto.setRecordedAt(policyEndorsement.getRecordedAt());
        dto.setRemarks(policyEndorsement.getRemarks());
        dto.setRevisedPremium(policyEndorsement.getRevisedPremium());
        dto.setRevisedSumInsured(policyEndorsement.getRevisedSumInsured());
        return dto;
    }

    public Page<PolicyEndorsementResponseDto> searchPolicyEndorsements(
            String endorsementNumber,
            UUID policyId,
            String endorsementType,
            String endorsementStatus,
            LocalDate effectiveDate,
            LocalDate effectiveDateFrom,
            LocalDate effectiveDateTo,
            LocalDateTime recordedAtFrom,
            LocalDateTime recordedAtTo,
            LocalDateTime createdAtFrom,
            LocalDateTime createdAtTo,
            Pageable pageable
    ) {

        Specification<PolicyEndorsement> specification = (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();

        if(endorsementNumber != null && !endorsementNumber.isBlank()) {
            specification = specification.and(PolicyEndorsementSpecification.hasEndorsementNumber(endorsementNumber));
        }
        if(policyId != null){
            specification = specification.and(PolicyEndorsementSpecification.hasPolicyId(policyId));
        }
        if(endorsementType != null && !endorsementType.isBlank()) {
            specification = specification.and(PolicyEndorsementSpecification.hasEndorsementType(endorsementType));
        }
        if(endorsementStatus != null && !endorsementStatus.isBlank()) {
            specification = specification.and(PolicyEndorsementSpecification.hasEndorsementStatus(endorsementStatus));
        }
        if(effectiveDate != null) {
            specification = specification.and(PolicyEndorsementSpecification.hasEffectiveDate(effectiveDate));
        }
        if(effectiveDateFrom != null) {
            specification = specification.and(PolicyEndorsementSpecification.hasEffectiveDateFrom(effectiveDateFrom));
        }
        if(effectiveDateTo != null) {
            specification = specification.and(PolicyEndorsementSpecification.hasEffectiveDateTo(effectiveDateTo));
        }
        if(recordedAtFrom != null) {
            specification = specification.and(PolicyEndorsementSpecification.hasRecordedAtFrom(recordedAtFrom));
        }
        if(recordedAtTo != null) {
            specification = specification.and(PolicyEndorsementSpecification.hasRecordedAtTo(recordedAtTo));
        }
        if(createdAtFrom != null) {
            specification = specification.and(PolicyEndorsementSpecification.hasCreatedAtFrom(createdAtFrom));
        }
        if(createdAtTo != null) {
            specification = specification.and(PolicyEndorsementSpecification.hasCreatedAtTo(createdAtTo));
        }

        return policyEndorsementRepository.findAll(specification, pageable).map(this::mapToDto);
    }
}
