package com.insurance.aurelia_system.pms.service;

import com.insurance.aurelia_system.pms.dto.PolicyApprovalResponseDto;
import com.insurance.aurelia_system.pms.entity.PolicyApproval;
import com.insurance.aurelia_system.pms.repository.PolicyApprovalRepository;
import com.insurance.aurelia_system.pms.specification.PolicyApprovalSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PolicyApprovalService {

    private final PolicyApprovalRepository policyApprovalRepository;
    public PolicyApprovalService(PolicyApprovalRepository policyApprovalRepository) {
        this.policyApprovalRepository = policyApprovalRepository;
    }

    private PolicyApprovalResponseDto mapToDto(PolicyApproval policyApproval){

        PolicyApprovalResponseDto dto = new PolicyApprovalResponseDto();
        dto.setPolicyId(policyApproval.getPolicyId());
        dto.setApprovalStatus(policyApproval.getApprovalStatus());
        dto.setApproverEmployeeCode(policyApproval.getApproverEmployeeCode());
        dto.setApprovalId(policyApproval.getApprovalId());
        dto.setActionAt(policyApproval.getActionAt());

        return dto;
    }

    public Page<PolicyApprovalResponseDto> searchPolicyApprovals(
            UUID policyId,
            String approverEmployeeCode,
            String approvalStatus,
            LocalDateTime actionAtFrom,
            LocalDateTime actionAtTo,
            Pageable pageable
    ){
        Specification<PolicyApproval> specification = (root, query, cb) -> cb.conjunction();
        if(policyId != null){
            specification = specification.and(PolicyApprovalSpecification.hasPolicyId(policyId));
        }
        if(approverEmployeeCode != null && !approverEmployeeCode.isBlank()){
            specification = specification.and(PolicyApprovalSpecification.hasApproverEmployeeCode(approverEmployeeCode));
        }
        if(approvalStatus != null && !approvalStatus.isBlank()){
            specification = specification.and(PolicyApprovalSpecification.hasApprovalStatus(approvalStatus));
        }
        if(actionAtFrom != null){
            specification = specification.and(PolicyApprovalSpecification.hasActionAtFrom(actionAtFrom));
        }
        if(actionAtTo != null){
            specification = specification.and(PolicyApprovalSpecification.hasActionAtTo(actionAtTo));
        }

        return policyApprovalRepository.findAll(specification, pageable).map(this::mapToDto);
    }
}
