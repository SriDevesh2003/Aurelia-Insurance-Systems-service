package com.insurance.aurelia_system.pms.controller;

import com.insurance.aurelia_system.pms.dto.PolicyStatusHistoryResponseDto;
import com.insurance.aurelia_system.pms.service.PolicyStatusHistoryService;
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
@RequestMapping("api/pms/policy-status-history")
public class PolicyStatusHistoryController {

    private final PolicyStatusHistoryService policyStatusHistoryService;
    public PolicyStatusHistoryController(PolicyStatusHistoryService policyStatusHistoryService) {
        this.policyStatusHistoryService = policyStatusHistoryService;
    }

    @GetMapping
    public Page<PolicyStatusHistoryResponseDto> getPolicyStatusHistory(
            @RequestParam(required = false) UUID policyId,
            @RequestParam(required = false) String previousStatus,
            @RequestParam(required = false) String newStatus,
            @RequestParam(required = false) String changedBy,
            @RequestParam(required = false) LocalDate effectiveDate,
            @RequestParam(required = false) LocalDate effectiveDateFrom,
            @RequestParam(required = false) LocalDate effectiveDateTo,
            @RequestParam(required = false) LocalDateTime changedAtFrom,
            @RequestParam(required = false) LocalDateTime changedAtTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size
            ){
        if(page < 0 || size < 1 || size > 500){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Pagination Parameters");
        }
        if (effectiveDateFrom != null && effectiveDateTo != null
                && effectiveDateFrom.isAfter(effectiveDateTo)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "effectiveDateFrom cannot be after effectiveDateTo"
            );
        }

        if (changedAtFrom != null && changedAtTo != null
                && changedAtFrom.isAfter(changedAtTo)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "changedAtFrom cannot be after changedAtTo"
            );
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by("historyId"));

        return policyStatusHistoryService.searchPolicyStatusHistory(
                policyId, previousStatus, newStatus, changedBy,
                effectiveDate, effectiveDateFrom, effectiveDateTo,
                changedAtFrom, changedAtTo, pageable
        );
    }
}
