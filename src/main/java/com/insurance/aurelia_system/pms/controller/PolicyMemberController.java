package com.insurance.aurelia_system.pms.controller;


import com.insurance.aurelia_system.pms.dto.PolicyMemberResponseDto;
import com.insurance.aurelia_system.pms.service.PolicyMemberService;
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
@RequestMapping("api/pms/policy-members")
public class PolicyMemberController {

    private final PolicyMemberService policyMemberService;
    public PolicyMemberController(PolicyMemberService policyMemberService){
        this.policyMemberService = policyMemberService;
    }

    @GetMapping
    public
    Page<PolicyMemberResponseDto> getPolicyMembers(

            @RequestParam(required = false) UUID policyId,
            @RequestParam(required = false) UUID memberId,
            @RequestParam(required = false) String coverageStatus,

            @RequestParam(required = false) LocalDateTime createdAt,
            @RequestParam(required = false) LocalDateTime createdAtFrom,
            @RequestParam(required = false) LocalDateTime createdAtTo,

            @RequestParam(required = false) LocalDateTime updatedAt,
            @RequestParam(required = false) LocalDateTime updatedAtFrom,
            @RequestParam(required = false) LocalDateTime updatedAtTo,

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size
    ){
        if(page < 0 || size < 1 || size > 5000){
            throw new ResponseStatusException
                    (HttpStatus.BAD_REQUEST, "invalid pagination parameters");
        }
        Pageable pageable = PageRequest.of(
                page, size,
                Sort.by("policyMemberId")
        );
        return policyMemberService.searchPolicyMembers(
                policyId, memberId, coverageStatus,
                createdAt, createdAtFrom, createdAtTo,
                updatedAt, updatedAtFrom, updatedAtTo, pageable
        );
    }

}
