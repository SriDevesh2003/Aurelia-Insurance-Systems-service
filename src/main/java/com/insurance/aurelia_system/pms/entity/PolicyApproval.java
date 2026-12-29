package com.insurance.aurelia_system.pms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "policy_approvals")
public class PolicyApproval {

    @Id
    @Column(name = "approval_id")
    private UUID approvalId;

    @Column(name = "policy_id", nullable = false)
    private UUID policyId;

    @Column(name = "approver_employee_code", nullable = false)
    private String approverEmployeeCode;

    @Column(name = "approval_status", nullable = false)
    private String approvalStatus;

    @Column(name = "comments")
    private String comments;

    @Column(name = "action_at", nullable = false)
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

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public LocalDateTime getActionAt() {
        return actionAt;
    }

    public void setActionAt(LocalDateTime actionAt) {
        this.actionAt = actionAt;
    }
}
