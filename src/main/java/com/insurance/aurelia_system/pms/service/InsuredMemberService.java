package com.insurance.aurelia_system.pms.service;

import com.insurance.aurelia_system.pms.dto.InsuredMemberResponseDto;
import com.insurance.aurelia_system.pms.entity.InsuredMember;
import com.insurance.aurelia_system.pms.repository.InsuredMemberRepository;
import com.insurance.aurelia_system.pms.specification.InsuredMemberSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class InsuredMemberService {

    private final InsuredMemberRepository insuredMemberRepository;
    public InsuredMemberService(InsuredMemberRepository insuredMemberRepository) {
        this.insuredMemberRepository = insuredMemberRepository;
    }

    InsuredMemberResponseDto mapToDto(InsuredMember insuredMember) {
        InsuredMemberResponseDto dto = new InsuredMemberResponseDto();
        dto.setCreatedAt(insuredMember.getCreatedAt());
        dto.setCustomerId(insuredMember.getCustomerId());
        dto.setMemberCode(insuredMember.getMemberCode());
        dto.setMemberId(insuredMember.getMemberId());
        dto.setMemberStatus(insuredMember.getMemberStatus());
        dto.setUpdatedAt(insuredMember.getUpdatedAt());
        return dto;
    }

    public Page<InsuredMemberResponseDto> searchInsuredMembers(
            UUID memberId,
            UUID customerId,
            String memberStatus,
            LocalDateTime createdAt,
            LocalDateTime createdAtFrom,
            LocalDateTime createdAtTo,
            LocalDateTime updatedAt,
            LocalDateTime updatedAtFrom,
            LocalDateTime updatedAtTo,
            Pageable pageable
    ){
        Specification<InsuredMember> specification = (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();

        if(memberId != null) {
            specification = specification.and(InsuredMemberSpecification.hasMemberId(memberId));
        }
        if(customerId != null) {
            specification = specification.and(InsuredMemberSpecification.hasCustomerId(customerId));
        }
        if(memberStatus != null) {
            specification = specification.and(InsuredMemberSpecification.hasMemberStatus(memberStatus));
        }
        if(createdAt != null){
            specification = specification.and(InsuredMemberSpecification.hasCreatedAt(createdAt));
        }
        if(createdAtFrom != null){
            specification = specification.and(InsuredMemberSpecification.hasCreatedAtFrom(createdAtFrom));
        }
        if(createdAtTo != null){
            specification = specification.and(InsuredMemberSpecification.hasCreatedAtTo(createdAtTo));
        }
        if(updatedAt != null){
            specification = specification.and(InsuredMemberSpecification.hasUpdatedAt(updatedAt));
        }
        if(updatedAtFrom != null){
            specification = specification.and(InsuredMemberSpecification.hasUpdatedAtFrom(updatedAtFrom));
        }
        if(updatedAtTo != null){
            specification = specification.and(InsuredMemberSpecification.hasUpdatedAtTo(updatedAtTo));
        }

        return insuredMemberRepository.findAll(specification, pageable).map(this::mapToDto);
    }
}
