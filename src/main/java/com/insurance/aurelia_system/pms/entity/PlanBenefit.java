package com.insurance.aurelia_system.pms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "plan_benefits")
public class PlanBenefit {

    @Id
    @Column(name = "benefit_id")
    private UUID benefitId;

    @Column(name = "plan_id", nullable = false)
    private UUID planId;

    @Column(name = "benefit_code", nullable = false)
    private String benefitCode;

    @Column(name = "benefit_name", nullable = false)
    private String benefitName;

    @Column(name = "coverage_limit", precision = 14, scale = 2)
    private BigDecimal coverageLimit;

    @Column(name = "description")
    private String description;

    @Column(name = "created_at", nullable = false)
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
