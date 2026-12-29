package com.insurance.aurelia_system.pms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "endorsement_member_changes")
public class EndorsementMemberChange {

    @Id
    @Column(name = "change_id")
    private UUID changeId;

    @Column(name = "endorsement_id", nullable = false)
    private UUID endorsementId;

    @Column(name = "member_id", nullable = false)
    private UUID memberId;

    @Column(name = "change_type", nullable = false)
    private String changeType;

    @Column(name = "effective_date", nullable = false)
    private LocalDate effectiveDate;

    @Column(name = "created_at", nullable = false)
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
