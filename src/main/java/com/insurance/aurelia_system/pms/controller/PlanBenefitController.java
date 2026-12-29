package com.insurance.aurelia_system.pms.controller;

import com.insurance.aurelia_system.pms.dto.PlanBenefitResponseDto;
import com.insurance.aurelia_system.pms.service.PlanBenefitService;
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
@RequestMapping("api/pms/plan-benefits")
public class PlanBenefitController {

    private final PlanBenefitService planBenefitService;
    public PlanBenefitController(PlanBenefitService planBenefitService) {
        this.planBenefitService = planBenefitService;
    }

    @GetMapping
    public Page<PlanBenefitResponseDto> getPlanBenefits(
            @RequestParam(required = false) UUID planId,
            @RequestParam(required = false) String benefitCode,
            @RequestParam(required = false) String benefitName,
            @RequestParam(required = false) LocalDateTime createdAtFrom,
            @RequestParam(required = false) LocalDateTime createdAtTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size
            ) {
        if (page < 0 || size < 1 || size > 500) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid pagination parameters"
            );
        }
        Pageable pageable = PageRequest.of(
                page, size, Sort.by("planId")
        );
        if((createdAtFrom != null && createdAtTo != null) && createdAtFrom.isAfter(createdAtTo)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid createdAt");
        }

        return planBenefitService.searchPlanBenefits(
                planId, benefitCode, benefitName,
                createdAtFrom, createdAtTo, pageable
        );
    }
}
