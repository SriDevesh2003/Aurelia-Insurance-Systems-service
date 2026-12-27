package com.insurance.aurelia_system.pms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "insurance_plans")
public class InsurancePlan {

    @Id
    @Column(name = "plan_id")
    private UUID planId;

    @Column(name = "plan_code", nullable = false, unique = true)
    private String planCode;

    @Column(name = "plan_name", nullable = false)
    private String planName;

    @Column(name = "plan_type", nullable = false)
    private String planType;

    @Column(name = "description")
    private String description;

    @Column(name = "default_sum_insured", nullable = false, precision = 14, scale = 2)
    private BigDecimal defaultSumInsured;

    @Column(name = "base_annual_premium", nullable = false, precision = 14, scale = 2)
    private BigDecimal baseAnnualPremium;

    @Column(name = "plan_status", nullable = false)
    private String planStatus;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime  createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    //Getters & Setters
    public UUID getPlanId() {
        return planId;
    }

    public void setPlanId(UUID planId) {
        this.planId = planId;
    }

    public String getPlanCode() {
        return planCode;
    }

    public void setPlanCode(String planCode) {
        this.planCode = planCode;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public String getPlanType() {
        return planType;
    }

    public void setPlanType(String planType) {
        this.planType = planType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getDefaultSumInsured() {
        return defaultSumInsured;
    }

    public void setDefaultSumInsured(BigDecimal defaultSumInsured) {
        this.defaultSumInsured = defaultSumInsured;
    }

    public BigDecimal getBaseAnnualPremium() {
        return baseAnnualPremium;
    }

    public void setBaseAnnualPremium(BigDecimal baseAnnualPremium) {
        this.baseAnnualPremium = baseAnnualPremium;
    }

    public String getPlanStatus() {
        return planStatus;
    }

    public void setPlanStatus(String planStatus) {
        this.planStatus = planStatus;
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
