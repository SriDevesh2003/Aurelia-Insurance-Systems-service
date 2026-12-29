package com.insurance.aurelia_system.pms.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class PolicyApprovalResponseDto {

    private UUID approvalId;
    private UUID policyId;
    private String approverEmployeeCode;
    private String approvalStatus;
    private LocalDateTime actionAt;

    //Getters & Setters
    public UUID getApprovalId() {
        return approvalId;
    }

    public void setApprovalId(UUID approvalId) {
        this.approvalId = approvalId;
    }

    public UUID getPolicyId() {
        return policyId;
    }

    public void setPolicyId(UUID policyId) {
        this.policyId = policyId;
    }

    public String getApproverEmployeeCode() {
        return approverEmployeeCode;
    }

    public void setApproverEmployeeCode(String approverEmployeeCode) {
        this.approverEmployeeCode = approverEmployeeCode;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public LocalDateTime getActionAt() {
        return actionAt;
    }

    public void setActionAt(LocalDateTime actionAt) {
        this.actionAt = actionAt;
    }
}
