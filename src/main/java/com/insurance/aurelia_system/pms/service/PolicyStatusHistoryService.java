package com.insurance.aurelia_system.pms.service;

import com.insurance.aurelia_system.pms.dto.PolicyStatusHistoryResponseDto;
import com.insurance.aurelia_system.pms.entity.PolicyStatusHistory;
import com.insurance.aurelia_system.pms.repository.PolicyStatusHistoryRepository;
import com.insurance.aurelia_system.pms.specification.PolicyStatusHistorySpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PolicyStatusHistoryService {

    private final PolicyStatusHistoryRepository policyStatusHistoryRepository;
    public PolicyStatusHistoryService(PolicyStatusHistoryRepository policyStatusHistoryRepository) {
        this.policyStatusHistoryRepository = policyStatusHistoryRepository;
    }

    private PolicyStatusHistoryResponseDto mapToDto(PolicyStatusHistory policyStatusHistory){
        PolicyStatusHistoryResponseDto dto = new PolicyStatusHistoryResponseDto();
        dto.setChangedAt(policyStatusHistory.getChangedAt());
        dto.setChangedBy(policyStatusHistory.getChangedBy());
        dto.setEffectiveDate(policyStatusHistory.getEffectiveDate());
        dto.setHistoryId(policyStatusHistory.getHistoryId());
        dto.setNewStatus(policyStatusHistory.getNewStatus());
        dto.setPreviousStatus(policyStatusHistory.getPreviousStatus());
        dto.setReason(policyStatusHistory.getReason());
        dto.setPolicyId(policyStatusHistory.getPolicyId());
        return dto;
    }

    public Page<PolicyStatusHistoryResponseDto> searchPolicyStatusHistory(
            UUID policyId,
            String previousStatus,
            String newStatus,
            String changedBy,
            LocalDate effectiveDate,
            LocalDate effectiveDateFrom,
            LocalDate effectiveDateTo,
            LocalDateTime changedAtFrom,
            LocalDateTime changedAtTo,
            Pageable pageable
    ){
        Specification<PolicyStatusHistory> specification = (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();

        if(policyId != null){
            specification = specification.and(PolicyStatusHistorySpecification.hasPolicyId(policyId));
        }
        if(previousStatus != null && !previousStatus.isBlank()){
            specification = specification.and(PolicyStatusHistorySpecification.hasPreviousStatus(previousStatus));
        }
        if(newStatus != null && !newStatus.isBlank()){
            specification = specification.and(PolicyStatusHistorySpecification.hasNewStatus(newStatus));
        }
        if(changedBy != null && !changedBy.isBlank()){
            specification = specification.and(PolicyStatusHistorySpecification.hasChangedBy(changedBy));
        }
        if(effectiveDate != null){
            specification = specification.and(PolicyStatusHistorySpecification.hasEffectiveDate(effectiveDate));
        }
        if(effectiveDateFrom != null){
            specification = specification.and(PolicyStatusHistorySpecification.hasEffectiveDateFrom(effectiveDateFrom));
        }
        if(effectiveDateTo != null){
            specification =  specification.and(PolicyStatusHistorySpecification.hasEffectiveDateTo(effectiveDateTo));
        }
        if(changedAtFrom != null){
            specification = specification.and(PolicyStatusHistorySpecification.hasChangedAtFrom(changedAtFrom));
        }
        if(changedAtTo != null){
            specification = specification.and(PolicyStatusHistorySpecification.hasChangedAtTo(changedAtTo));
        }

        return policyStatusHistoryRepository.findAll(specification, pageable).map(this::mapToDto);
    }
}
