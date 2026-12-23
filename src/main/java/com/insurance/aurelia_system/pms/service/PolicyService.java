package com.insurance.aurelia_system.pms.service;


import com.insurance.aurelia_system.pms.dto.PolicyResponseDto;
import com.insurance.aurelia_system.pms.entity.Policy;
import com.insurance.aurelia_system.pms.repository.PolicyRepository;
import com.insurance.aurelia_system.pms.specification.PolicySpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Service
public class PolicyService {

    private final PolicyRepository policyRepository;
    @Autowired
    public PolicyService(PolicyRepository policyRepository){
        this.policyRepository = policyRepository;
    }

    private PolicyResponseDto mapToDto(Policy policy){

        PolicyResponseDto dto = new PolicyResponseDto();

        dto.setPolicyId(policy.getPolicyId());
        dto.setPolicyNumber(policy.getPolicyNumber());
        dto.setAnnualPremium(policy.getAnnualPremium());
        dto.setCustomerId(policy.getCustomerId());
        dto.setPlanId(policy.getPlanId());
        dto.setPolicyStartDate(policy.getPolicyStartDate());
        dto.setPolicyEndDate(policy.getPolicyEndDate());
        dto.setPolicyStatus(policy.getPolicyStatus());

        return dto;
    }

    //Methods to get data from database.
    public Page<PolicyResponseDto> searchPolicies(
            String policyStatus,
            UUID customerId,
            UUID planId,
            LocalDateTime updatedAt,
            LocalDateTime updatedAtFrom,
            LocalDateTime updatedAtTo,
            LocalDateTime createdAt,
            LocalDateTime createdAtFrom,
            LocalDateTime createdAtTo,
            Pageable pageable
    ) {

        Specification<Policy> specification =
                (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();

        if (policyStatus != null) {
            specification = specification.and(
                    PolicySpecification.hasPolicyStatus(policyStatus)
            );
        }

        if (customerId != null) {
            specification = specification.and(
                    PolicySpecification.hasCustomerId(customerId)
            );
        }

        if (planId != null) {
            specification = specification.and(
                    PolicySpecification.hasPlanId(planId)
            );
        }

        if(updatedAt != null){
            specification = specification.and(
                    PolicySpecification.hasUpdatedAt(updatedAt)
            );
        }
        if(updatedAtFrom != null){
            specification = specification.and(
                    PolicySpecification.hasUpdatedAtFrom(updatedAtFrom));
        }
        if(updatedAtTo != null){
            specification = specification.and(
                    PolicySpecification.hasUpdatedAtTo(updatedAtTo)
            );
        }
        if(createdAt != null){
            specification = specification.and(
                    PolicySpecification.hasCreatedAt(createdAt)
            );
        }
        if(createdAtFrom != null){
            specification = specification.and(
                    PolicySpecification.hasCreatedAtFrom(createdAtFrom));
        }
        if(createdAtTo != null){
            specification = specification.and(
                    PolicySpecification.hasCreatedAtTo(createdAtTo)
            );
        }
        return policyRepository.findAll(specification, pageable)
                .map(this::mapToDto);
    }

    public List<PolicyResponseDto> getAllPolicies(){
        return policyRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }
    public PolicyResponseDto getPolicyById(UUID id){
        return policyRepository.findById(id).map(this::mapToDto)
                .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Policy not found: " + id));
    }
    //
    public PolicyResponseDto getPolicyByPolicyNumber(String policyNumber){
        return policyRepository.findByPolicyNumber(policyNumber).map(this::mapToDto)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Policy not found: " + policyNumber));
    }
}
