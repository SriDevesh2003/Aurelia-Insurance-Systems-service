package com.insurance.aurelia_system.pms.controller;

import com.insurance.aurelia_system.pms.dto.InsuredMemberResponseDto;
import com.insurance.aurelia_system.pms.entity.InsuredMember;
import com.insurance.aurelia_system.pms.service.InsuredMemberService;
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
@RequestMapping("api/pms/insured-members")
public class InsuredMemberController {

    private final InsuredMemberService insuredMemberService;
    public InsuredMemberController(InsuredMemberService insuredMemberService) {
        this.insuredMemberService = insuredMemberService;
    }

    @GetMapping
    public Page<InsuredMemberResponseDto> getInsuredMembers(
            @RequestParam(required = false) UUID memberId,
            @RequestParam(required = false) UUID customerId,
            @RequestParam(required = false) String memberStatus,
            @RequestParam(required = false) LocalDateTime createdAt,
            @RequestParam(required = false) LocalDateTime createdAtFrom,
            @RequestParam(required = false) LocalDateTime createdAtTo,
            @RequestParam(required = false) LocalDateTime updateAt,
            @RequestParam(required = false) LocalDateTime updatedAtFrom,
            @RequestParam(required = false) LocalDateTime updatedAtTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size
            ) {
        if(page < 0 || size < 1 || size > 5000){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid pagination parameters");
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by("memberId"));

        return insuredMemberService.searchInsuredMembers(
                memberId, customerId, memberStatus,
                createdAt, createdAtFrom, createdAtTo, updateAt,
                updatedAtFrom, updatedAtTo, pageable
        );
    }
}
