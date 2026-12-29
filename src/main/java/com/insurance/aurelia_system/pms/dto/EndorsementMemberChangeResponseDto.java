package com.insurance.aurelia_system.pms.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class EndorsementMemberChangeResponseDto {

    private UUID changeId;
    private UUID endorsementId;
    private UUID memberId;
    private String changeType;
    private LocalDate effectiveDate;
    private LocalDateTime createdAt;

    //Getters & Setters
    public UUID getChangeId() {
        return changeId;
    }

    public void setChangeId(UUID changeId) {
        this.changeId = changeId;
    }

    public UUID getEndorsementId() {
        return endorsementId;
    }

    public void setEndorsementId(UUID endorsementId) {
        this.endorsementId = endorsementId;
    }

    public UUID getMemberId() {
        return memberId;
    }

    public void setMemberId(UUID memberId) {
        this.memberId = memberId;
    }

    public String getChangeType() {
        return changeType;
    }

    public void setChangeType(String changeType) {
        this.changeType = changeType;
    }

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
