package com.insurance.aurelia_system.pms.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "policy_members")
public class PolicyMember {

    @Id
    @Column(name = "policy_member_id")
    private UUID policyMemberId;

    @Column(name = "policy_id", nullable = false)
    private UUID policyId;

    @Column(name = "member_id", nullable = false)
    private UUID memberId;

    @Column(name = "coverage_start_date", nullable = false)
    private LocalDate coverageStartDate;

    @Column(name = "coverage_end_date")
    private LocalDate coverageEndDate;

    @Column(name = "individual_sum_insured", nullable = false, precision = 14, scale = 2)
    private BigDecimal individualSumInsured;

    @Column(name = "member_premium", precision = 14, scale = 2)
    private BigDecimal memberPremium;

    @Column(name = "coverage_status", nullable = false)
    private String coverageStatus;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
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
