package com.insurance.aurelia_system.pms.controller;

import com.insurance.aurelia_system.pms.dto.InsurancePlanResponseDto;
import com.insurance.aurelia_system.pms.service.InsurancePlanService;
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

@RestController
@RequestMapping("api/pms/insurance-plans")
public class InsurancePlanController {

    private final InsurancePlanService insurancePlanService;
    public InsurancePlanController(InsurancePlanService insurancePlanService) {
        this.insurancePlanService = insurancePlanService;
    }

    @GetMapping
    public Page<InsurancePlanResponseDto> getInsurancePlans(
            @RequestParam(required = false) String planCode,
            @RequestParam(required = false) String planType,
            @RequestParam(required = false) String planStatus,
            @RequestParam(required = false) LocalDateTime createdAt,
            @RequestParam(required = false) LocalDateTime createdAtFrom,
            @RequestParam(required = false) LocalDateTime createdAtTo,
            @RequestParam(required = false) LocalDateTime updatedAt,
            @RequestParam(required = false) LocalDateTime updatedAtFrom,
            @RequestParam(required = false) LocalDateTime updatedAtTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size
            ) {
        if(page < 0 || size < 1 || size > 5000){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Pagination Parameters");
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by("planId"));

        return insurancePlanService.searchInsurancePlans(
                planCode, planType, planStatus,
                createdAt, createdAtFrom, createdAtTo,
                updatedAt, updatedAtFrom, updatedAtTo, pageable
        );
    }
}
