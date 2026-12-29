package com.insurance.aurelia_system.pms.controller;

import com.insurance.aurelia_system.pms.dto.EndorsementMemberChangeResponseDto;
import com.insurance.aurelia_system.pms.service.EndorsementMemberChangeService;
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
@RequestMapping("api/pms/endorsement-member-changes")
public class EndorsementMemberChangeController {

    private final EndorsementMemberChangeService endorsementMemberChangeService;
    public EndorsementMemberChangeController(EndorsementMemberChangeService endorsementMemberChangeService) {
        this.endorsementMemberChangeService = endorsementMemberChangeService;
    }

    @GetMapping
    public Page<EndorsementMemberChangeResponseDto> getEndorsementMemberChanges(
            @RequestParam(required = false) UUID endorsementId,
            @RequestParam(required = false) UUID memberId,
            @RequestParam(required = false) String changeType,
            @RequestParam(required = false) LocalDate effectiveDate,
            @RequestParam(required = false) LocalDate effectiveDateFrom,
            @RequestParam(required = false) LocalDate effectiveDateTo,
            @RequestParam(required = false) LocalDateTime createdAtFrom,
            @RequestParam(required = false) LocalDateTime createdAtTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "100") int size
            ){
        if(page < 0 || size < 1 || size > 500) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Pagination Parameters");
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by("endorsementId"));

        if((createdAtFrom != null && createdAtTo != null) && createdAtFrom.isAfter(createdAtTo)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Created Date Parameters");
        }
        if((effectiveDateFrom != null && effectiveDateTo != null) && effectiveDateFrom.isAfter(effectiveDateTo)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Updated Date Parameters");
        }

        return endorsementMemberChangeService.searchEndorsementMemberChanges(
                endorsementId, memberId, changeType, effectiveDate,
                effectiveDateFrom, effectiveDateTo, createdAtFrom, createdAtTo,
                pageable
        );
    }
}
