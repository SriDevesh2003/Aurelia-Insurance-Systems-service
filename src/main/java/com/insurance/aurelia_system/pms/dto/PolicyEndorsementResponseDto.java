package com.insurance.aurelia_system.pms.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class PolicyEndorsementResponseDto {

    private UUID endorsementId;
    private String endorsementNumber;
    private UUID policyId;
    private String endorsementType;
    private LocalDate effectiveDate;
    private LocalDateTime recordedAt;
    private BigDecimal previousPremium;
    private BigDecimal revisedPremium;
    private BigDecimal previousSumInsured;
    private BigDecimal revisedSumInsured;
    private String endorsementStatus;
    private String remarks;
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
