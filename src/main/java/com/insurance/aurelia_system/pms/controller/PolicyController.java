package com.insurance.aurelia_system.pms.controller;


import com.insurance.aurelia_system.pms.dto.PolicyResponseDto;
import com.insurance.aurelia_system.pms.service.PolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/pms/policies")
public class PolicyController {

    private final PolicyService policyService;
    @Autowired
    public PolicyController(PolicyService policyService){
        this.policyService = policyService;
    }

    @GetMapping
    public Page<PolicyResponseDto> getAllPolicies(
            @RequestParam(required = false) String policyStatus,
            @RequestParam(required = false) UUID customerId,
            @RequestParam(required = false) UUID planId,
            @RequestParam(required = false) LocalDateTime updatedAt,
            @RequestParam(required = false) LocalDateTime updatedAtFrom,
            @RequestParam(required = false) LocalDateTime updatedAtTo,
            @RequestParam(required = false) LocalDateTime createdAt,
            @RequestParam(required = false) LocalDateTime createdAtFrom,
            @RequestParam(required = false) LocalDateTime createdAtTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size
            ){
        if (page < 0 || size < 1 || size > 5000) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid pagination parameters"
            );
        }

         Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("policyNumber")
        );
        return policyService.searchPolicies(
                policyStatus,
                customerId,
                planId,

                updatedAt,
                //greaterThan&EqualTo
                updatedAtFrom,
                //strictlyLessThan
                updatedAtTo,

                createdAt,
                //greaterThan&EqualTo
                createdAtFrom,
                //strictlyLessThan
                createdAtTo,

                pageable
        );
    }

    @GetMapping("/byId/{policyId}")
    public PolicyResponseDto getPolicyById(
            @PathVariable UUID policyId){
        return policyService.getPolicyById(policyId);
    }

    @GetMapping("/byPolicyNumber/{policyNumber}")
    public PolicyResponseDto getPolicyByPolicyNumber(
            @PathVariable String policyNumber){
        return policyService.getPolicyByPolicyNumber(policyNumber);
    }
}
