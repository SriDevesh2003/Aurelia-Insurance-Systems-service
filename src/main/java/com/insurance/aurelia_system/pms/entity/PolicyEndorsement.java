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
@Table(name = "policy_endorsements")
public class PolicyEndorsement {

    @Id
    @Column(name = "endorsement_id")
    private UUID endorsementId;

    @Column(name = "endorsement_number", nullable = false,  unique = true)
    private String endorsementNumber;

    @Column(name = "policy_id", nullable = false)
    private UUID policyId;

    @Column(name = "endorsement_type", nullable = false)
    private String endorsementType;

    @Column(name = "effective_date", nullable = false)
    private LocalDate effectiveDate;

    @Column(name = "recorded_at", nullable = false)
    private LocalDateTime recordedAt;

    @Column(name = "previous_premium", precision = 14, scale = 2)
    private BigDecimal previousPremium;

    @Column(name = "revised_premium", precision = 14, scale = 2)
    private BigDecimal revisedPremium;

    @Column(name = "previous_sum_insured", precision = 14, scale = 2)
    private BigDecimal previousSumInsured;

    @Column(name = "revised_sum_insured", precision = 14, scale = 2)
    private BigDecimal revisedSumInsured;

    @Column(name = "endorsement_status", nullable = false)
    private String endorsementStatus;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    //Getters & Setters
    public UUID getEndorsementId() {
        return endorsementId;
    }

    public void setEndorsementId(UUID endorsementId) {
        this.endorsementId = endorsementId;
    }

    public String getEndorsementNumber() {
        return endorsementNumber;
    }

    public void setEndorsementNumber(String endorsementNumber) {
        this.endorsementNumber = endorsementNumber;
    }

    public UUID getPolicyId() {
        return policyId;
    }

    public void setPolicyId(UUID policyId) {
        this.policyId = policyId;
    }

    public String getEndorsementType() {
        return endorsementType;
    }

    public void setEndorsementType(String endorsementType) {
        this.endorsementType = endorsementType;
    }

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(LocalDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }

    public BigDecimal getPreviousPremium() {
        return previousPremium;
    }

    public void setPreviousPremium(BigDecimal previousPremium) {
        this.previousPremium = previousPremium;
    }

    public BigDecimal getRevisedPremium() {
        return revisedPremium;
    }

    public void setRevisedPremium(BigDecimal revisedPremium) {
        this.revisedPremium = revisedPremium;
    }

    public BigDecimal getPreviousSumInsured() {
        return previousSumInsured;
    }

    public void setPreviousSumInsured(BigDecimal previousSumInsured) {
        this.previousSumInsured = previousSumInsured;
    }

    public BigDecimal getRevisedSumInsured() {
        return revisedSumInsured;
    }

    public void setRevisedSumInsured(BigDecimal revisedSumInsured) {
        this.revisedSumInsured = revisedSumInsured;
    }

    public String getEndorsementStatus() {
        return endorsementStatus;
    }

    public void setEndorsementStatus(String endorsementStatus) {
        this.endorsementStatus = endorsementStatus;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
