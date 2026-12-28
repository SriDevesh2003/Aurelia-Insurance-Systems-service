package com.insurance.aurelia_system.pms.controller;

import com.insurance.aurelia_system.pms.dto.PolicyEndorsementResponseDto;
import com.insurance.aurelia_system.pms.service.PolicyEndorsementService;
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

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("api/pms/policy-endorsements")
public class PolicyEndorsementController {

    private final PolicyEndorsementService policyEndorsementService;
    public PolicyEndorsementController(PolicyEndorsementService policyEndorsementService) {
        this.policyEndorsementService = policyEndorsementService;
    }

    @GetMapping
    public Page<PolicyEndorsementResponseDto> getPolicyEndorsements(
            @RequestParam(required = false) String endorsementNumber,
            @RequestParam(required = false) UUID policyId,
            @RequestParam(required = false) String endorsementType,
            @RequestParam(required = false) String endorsementStatus,
            @RequestParam(required = false) LocalDate effectiveDate,
            @RequestParam(required = false) LocalDate effectiveDateFrom,
            @RequestParam(required = false) LocalDate effectiveDateTo,
            @RequestParam(required = false) LocalDateTime recordedAtFrom,
            @RequestParam(required = false) LocalDateTime recordedAtTo,
            @RequestParam(required = false) LocalDateTime createdAtFrom,
            @RequestParam(required = false) LocalDateTime createdAtTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size
            ) {
        if(page < 0 || size < 1 || size > 5000) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Pagination Parameters");
        }
        if((effectiveDateFrom != null && effectiveDateTo != null) && effectiveDateFrom.isAfter(effectiveDateTo)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Effective Date Parameters");
        }
        if((recordedAtFrom != null && recordedAtTo != null) && recordedAtFrom.isAfter(recordedAtTo)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Recorded At Parameters");
        }
        if((createdAtFrom != null && createdAtTo != null) && createdAtFrom.isAfter(createdAtTo)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Created At Parameters");
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by("endorsementId"));

        return policyEndorsementService.searchPolicyEndorsements(
                endorsementNumber, policyId, endorsementType, endorsementStatus,
                effectiveDate, effectiveDateFrom, effectiveDateTo,
                recordedAtFrom, recordedAtTo, createdAtFrom, createdAtTo, pageable
        );
    }
}
