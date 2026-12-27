package com.insurance.aurelia_system.pms.service;

import com.insurance.aurelia_system.pms.dto.PolicyMemberResponseDto;
import com.insurance.aurelia_system.pms.entity.PolicyMember;
import com.insurance.aurelia_system.pms.repository.PolicyMemberRepository;
import com.insurance.aurelia_system.pms.specification.PolicyMemberSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PolicyMemberService {

    private final PolicyMemberRepository policyMemberRepository;
    public PolicyMemberService(PolicyMemberRepository policyMemberRepository){
        this.policyMemberRepository = policyMemberRepository;
    }

    private PolicyMemberResponseDto mapToDto(PolicyMember policyMember){
        PolicyMemberResponseDto dto = new PolicyMemberResponseDto();
        dto.setPolicyMemberId(policyMember.getPolicyMemberId());
        dto.setCoverageEndDate(policyMember.getCoverageEndDate());
        dto.setCoverageStartDate(policyMember.getCoverageStartDate());
        dto.setCoverageStatus(policyMember.getCoverageStatus());
        dto.setCreatedAt(policyMember.getCreatedAt());
        dto.setIndividualSumInsured(policyMember.getIndividualSumInsured());
        dto.setMemberId(policyMember.getMemberId());
        dto.setMemberPremium(policyMember.getMemberPremium());
        dto.setPolicyId(policyMember.getPolicyId());
        dto.setUpdatedAt(policyMember.getUpdatedAt());
        return dto;
    }

    public Page<PolicyMemberResponseDto> searchPolicyMembers(
            UUID policyId,
            UUID memberId,
            String coverageStatus,
            LocalDateTime createdAt,
            LocalDateTime createdAtFrom,
            LocalDateTime createdAtTo,
            LocalDateTime updatedAt,
            LocalDateTime updatedAtFrom,
            LocalDateTime updatedAtTo,
            Pageable pageable
    ){
        Specification<PolicyMember> specification = (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();

        if(policyId != null){
            specification = specification.and(PolicyMemberSpecification.hasPolicyId(policyId));
        }
        if(memberId != null){
            specification = specification.and(PolicyMemberSpecification.hasMemberId(memberId));
        }
        if(coverageStatus != null){
            specification = specification.and(PolicyMemberSpecification.hasCoverageStatus(coverageStatus));
        }
        if(createdAt != null){
            specification = specification.and(PolicyMemberSpecification.hasCreatedAt(createdAt));
        }
        if(createdAtFrom != null){
            specification = specification.and(PolicyMemberSpecification.hasCreatedAtFrom(createdAtFrom));
        }
        if(createdAtTo != null){
            specification = specification.and(PolicyMemberSpecification.hasCreatedAtTo(createdAtTo));
        }
        if(updatedAt != null){
            specification = specification.and(PolicyMemberSpecification.hasUpdatedAt(updatedAt));
        }
        if(updatedAtFrom != null){
            specification = specification.and(PolicyMemberSpecification.hasUpdatedAtFrom(updatedAtFrom));
        }
        if(updatedAtTo != null){
            specification = specification.and(PolicyMemberSpecification.hasUpdatedAtTo(updatedAtTo));
        }

        return policyMemberRepository.findAll(specification, pageable).map(this::mapToDto);
    }
}
