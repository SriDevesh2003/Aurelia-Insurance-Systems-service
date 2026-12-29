package com.insurance.aurelia_system.pms.service;

import com.insurance.aurelia_system.pms.dto.EndorsementMemberChangeResponseDto;
import com.insurance.aurelia_system.pms.entity.EndorsementMemberChange;
import com.insurance.aurelia_system.pms.repository.EndorsementMemberChangeRepository;
import com.insurance.aurelia_system.pms.specification.EndorsementMemberChangeSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class EndorsementMemberChangeService {

    private final EndorsementMemberChangeRepository  endorsementMemberChangeRepository;
    public  EndorsementMemberChangeService(EndorsementMemberChangeRepository endorsementMemberChangeRepository) {
        this.endorsementMemberChangeRepository = endorsementMemberChangeRepository;
    }

    private EndorsementMemberChangeResponseDto mapToDto(EndorsementMemberChange endorsementMemberChange) {

        EndorsementMemberChangeResponseDto dto = new EndorsementMemberChangeResponseDto();
        dto.setChangeId(endorsementMemberChange.getChangeId());
        dto.setChangeType(endorsementMemberChange.getChangeType());
        dto.setCreatedAt(endorsementMemberChange.getCreatedAt());
        dto.setEffectiveDate(endorsementMemberChange.getEffectiveDate());
        dto.setEndorsementId(endorsementMemberChange.getEndorsementId());
        dto.setMemberId(endorsementMemberChange.getMemberId());

        return dto;
    }

    public Page<EndorsementMemberChangeResponseDto> searchEndorsementMemberChanges(
            UUID endorsementId,
            UUID memberId,
            String changeType,
            LocalDate effectiveDate,
            LocalDate effectiveDateFrom,
            LocalDate effectiveDateTo,
            LocalDateTime createdAtFrom,
            LocalDateTime createdAtTo,
            Pageable pageable
    ){
        Specification<EndorsementMemberChange> specification = (root, query, cb) -> cb.conjunction();
        if(endorsementId != null){
            specification = specification.and(EndorsementMemberChangeSpecification.hasEndorsementId(endorsementId));
        }
        if(memberId != null){
            specification = specification.and(EndorsementMemberChangeSpecification.hasMemberId(memberId));
        }
        if(changeType != null){
            specification = specification.and(EndorsementMemberChangeSpecification.hasChangeType(changeType));
        }
        if(effectiveDate != null){
            specification = specification.and(EndorsementMemberChangeSpecification.hasEffectiveDate(effectiveDate));
        }
        if(effectiveDateFrom != null){
            specification = specification.and(EndorsementMemberChangeSpecification.hasEffectiveDateFrom(effectiveDateFrom));
        }
        if(effectiveDateTo != null){
            specification = specification.and(EndorsementMemberChangeSpecification.hasEffectiveDateTo(effectiveDateTo));
        }
        if(createdAtFrom != null){
            specification = specification.and(EndorsementMemberChangeSpecification.hasCreatedAtFrom(createdAtFrom));
        }
        if(createdAtTo != null){
            specification = specification.and(EndorsementMemberChangeSpecification.hasCreatedAtTo(createdAtTo));
        }

        return endorsementMemberChangeRepository.findAll(specification, pageable).map(this::mapToDto);
    }
}
