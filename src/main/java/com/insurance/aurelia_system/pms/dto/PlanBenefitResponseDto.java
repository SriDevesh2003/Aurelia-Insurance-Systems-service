package com.insurance.aurelia_system.pms.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class PlanBenefitResponseDto {

    private UUID benefitId;
    private UUID planId;
    private String benefitCode;
    private String benefitName;
    private BigDecimal coverageLimit;
    private LocalDateTime createdAt;

    //Getters & Setters
    public UUID getBenefitId() {
        return benefitId;
    }

    public void setBenefitId(UUID benefitId) {
        this.benefitId = benefitId;
    }

    public UUID getPlanId() {
        return planId;
    }

    public void setPlanId(UUID planId) {
        this.planId = planId;
    }

    public String getBenefitCode() {
        return benefitCode;
    }

    public void setBenefitCode(String benefitCode) {
        this.benefitCode = benefitCode;
    }

    public String getBenefitName() {
        return benefitName;
    }

    public void setBenefitName(String benefitName) {
        this.benefitName = benefitName;
    }

    public BigDecimal getCoverageLimit() {
        return coverageLimit;
    }

    public void setCoverageLimit(BigDecimal coverageLimit) {
        this.coverageLimit = coverageLimit;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
