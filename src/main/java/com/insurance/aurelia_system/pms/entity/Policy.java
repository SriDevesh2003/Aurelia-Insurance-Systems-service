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
@Table(name = "policies")

public class Policy {

    @Id
    @Column(name = "policy_id")
    private UUID policyId;

    @Column(name = "policy_number", nullable = false, unique = true)
    private String policyNumber;

    @Column(name = "customer_id", nullable = false)
    private UUID customerId;

    @Column(name = "plan_id", nullable = false)
    private UUID planId;

    @Column(name = "previous_policy_id")
    private UUID previousPolicyId;

    @Column(name = "policy_start_date", nullable = false)
    private LocalDate policyStartDate;

    @Column(name = "policy_end_date", nullable = false)
    private LocalDate policyEndDate;

    @Column(name = "issue_date", nullable = false)
    private LocalDate issueDate;

    @Column(name = "annual_premium", nullable = false, precision = 14, scale = 2)
    private BigDecimal annualPremium;

    @Column(name = "policy_status", nullable = false)
    private String policyStatus;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;


    //Getters & Setters
    public UUID getPolicyId(){
        return policyId;
    }
    public void setPolicyId(UUID policyId){
        this.policyId = policyId;
    }

    public String getPolicyNumber(){
        return policyNumber;
    }
    public void setPolicyNumber(String policyNumber){
        this.policyNumber = policyNumber;
    }

    public UUID getCustomerId(){
        return customerId;
    }
    public void setCustomerId(UUID customerId){
        this.customerId = customerId;
    }

    public UUID getPlanId(){
        return planId;
    }
    public void setPlanId(UUID planId){
        this.planId = planId;
    }

    public UUID getPreviousPolicyId(){
        return previousPolicyId;
    }
    public void setPreviousPolicyID(UUID previousPolicyId){
        this.previousPolicyId = previousPolicyId;
    }

    public LocalDate getPolicyStartDate(){
        return policyStartDate;
    }
    public void setPolicyStartDate(LocalDate policyStartDate){
        this.policyStartDate = policyStartDate;
    }

    public LocalDate getPolicyEndDate(){
        return policyEndDate;
    }
    public void setPolicyEndDate(LocalDate policyEndDate){
        this.policyEndDate = policyEndDate;
    }

    public LocalDate getIssueDate(){
        return issueDate;
    }
    public void setIssueDate(LocalDate issueDate){
        this.issueDate = issueDate;
    }

    public BigDecimal getAnnualPremium(){
        return annualPremium;
    }
    public void setAnnualPremium(BigDecimal annualPremium){
        this.annualPremium = annualPremium;
    }

    public String getPolicyStatus(){
        return policyStatus;
    }
    public void setPolicyStatus(String policyStatus){
        this.policyStatus = policyStatus;
    }

    public LocalDateTime getCreatedAt(){
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt(){
        return updatedAt;
    }
    public void setUpdatedAt(LocalDateTime updatedAt){
        this.updatedAt = updatedAt;
    }
}
