package com.insurance.aurelia_system.pms.specification;

import com.insurance.aurelia_system.pms.entity.EndorsementMemberChange;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class EndorsementMemberChangeSpecification {

    public static Specification<EndorsementMemberChange> hasEndorsementId(UUID endorsementId) {
        return (root, query, cb) ->
                cb.equal(root.get("endorsementId"), endorsementId);
    }

    public static Specification<EndorsementMemberChange> hasMemberId(UUID memberId) {
        return (root, query, cb) ->
                cb.equal(root.get("memberId"), memberId);
    }

    public static Specification<EndorsementMemberChange> hasChangeType(String changeType) {
        return (root, query, cb) ->
                cb.equal(root.get("changeType"), changeType);
    }

    public static Specification<EndorsementMemberChange> hasEffectiveDate(LocalDate effectiveDate) {
        return (root, query, cb) ->
                cb.equal(root.get("effectiveDate"), effectiveDate);
    }

    public static Specification<EndorsementMemberChange> hasEffectiveDateFrom(LocalDate effectiveDateFrom) {
        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(root.get("effectiveDate"), effectiveDateFrom);
    }

    public static Specification<EndorsementMemberChange> hasEffectiveDateTo(LocalDate effectiveDateTo) {
        return (root, query, cb) ->
                cb.lessThan(root.get("effectiveDate"), effectiveDateTo);
    }

    public static Specification<EndorsementMemberChange> hasCreatedAtFrom(LocalDateTime createdAtFrom) {
        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(root.get("createdAt"), createdAtFrom);
    }

    public static Specification<EndorsementMemberChange> hasCreatedAtTo(LocalDateTime createdAtTo) {
        return (root, query, cb) ->
                cb.lessThan(root.get("createdAt"), createdAtTo);
    }
}
