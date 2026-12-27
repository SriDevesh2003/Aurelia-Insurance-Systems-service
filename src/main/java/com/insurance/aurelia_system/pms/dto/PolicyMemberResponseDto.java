package com.insurance.aurelia_system.pms.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class PolicyMemberResponseDto {

    private UUID policyMemberId;
    private UUID policyId;
    private UUID memberId;
    private LocalDate coverageStartDate;
    private LocalDate coverageEndDate;
    private BigDecimal individualSumInsured;
    private BigDecimal memberPremium;
    private String coverageStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    //Getters & Setters

    public UUID getPolicyMemberId() {
        return policyMemberId;
    }

    public void setPolicyMemberId(UUID policyMemberId) {
        this.policyMemberId = policyMemberId;
    }

    public UUID getPolicyId() {
        return policyId;
    }

    public void setPolicyId(UUID policyId) {
        this.policyId = policyId;
    }

    public UUID getMemberId() {
        return memberId;
    }

    public void setMemberId(UUID memberId) {
        this.memberId = memberId;
    }

    public LocalDate getCoverageStartDate() {
        return coverageStartDate;
    }

    public void setCoverageStartDate(LocalDate coverageStartDate) {
        this.coverageStartDate = coverageStartDate;
    }

    public LocalDate getCoverageEndDate() {
        return coverageEndDate;
    }

    public void setCoverageEndDate(LocalDate coverageEndDate) {
        this.coverageEndDate = coverageEndDate;
    }

    public BigDecimal getIndividualSumInsured() {
        return individualSumInsured;
    }

    public void setIndividualSumInsured(BigDecimal individualSumInsured) {
        this.individualSumInsured = individualSumInsured;
    }

    public BigDecimal getMemberPremium() {
        return memberPremium;
    }

    public void setMemberPremium(BigDecimal memberPremium) {
        this.memberPremium = memberPremium;
    }

    public String getCoverageStatus() {
        return coverageStatus;
    }

    public void setCoverageStatus(String coverageStatus) {
        this.coverageStatus = coverageStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
