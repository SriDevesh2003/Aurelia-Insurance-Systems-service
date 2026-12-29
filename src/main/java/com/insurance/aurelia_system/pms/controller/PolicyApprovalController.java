package com.insurance.aurelia_system.pms.controller;

import com.insurance.aurelia_system.pms.dto.PolicyApprovalResponseDto;
import com.insurance.aurelia_system.pms.service.PolicyApprovalService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("api/pms/policy-approvals")
public class PolicyApprovalController {

    private final PolicyApprovalService policyApprovalService;
    public PolicyApprovalController(PolicyApprovalService policyApprovalService) {
        this.policyApprovalService = policyApprovalService;
    }

    @GetMapping
    public Page<PolicyApprovalResponseDto> getPolicyApprovals(
            @RequestParam(required = false) UUID policyId,
            @RequestParam(required = false) String approverEmployeeCode,
            @RequestParam(required = false) String approvalStatus,
            @RequestParam(required = false) LocalDateTime actionAtFrom,
            @RequestParam(required = false) LocalDateTime actionAtTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size
    ) {
        if (page < 0 || size < 1 || size > 500) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid pagination parameters"
            );
        }
        Pageable pageable = PageRequest.of(
                page, size, Sort.by("policyId")
        );
        if((actionAtFrom != null && actionAtTo != null) && actionAtFrom.isAfter(actionAtTo)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid actionAt");
        }

        return policyApprovalService.searchPolicyApprovals(
                policyId, approverEmployeeCode, approvalStatus,
                actionAtFrom, actionAtTo, pageable
        );
    }
}
