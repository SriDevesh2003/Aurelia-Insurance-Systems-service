package com.insurance.aurelia_system.pms.specification;

import com.insurance.aurelia_system.pms.entity.PolicyEndorsement;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class PolicyEndorsementSpecification {

    public static Specification<PolicyEndorsement> hasEndorsementNumber(String endorsementNumber) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("endorsementNumber"), endorsementNumber);
    }
    public static Specification<PolicyEndorsement> hasPolicyId(UUID policyId) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("policyId"), policyId);
    }
    public static Specification<PolicyEndorsement> hasEndorsementType(String endorsementType) {
        return (root, query, criteriaBuilder) ->  criteriaBuilder.equal(root.get("endorsementType"), endorsementType);
    }
    public static Specification<PolicyEndorsement> hasEndorsementStatus(String endorsementStatus) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("endorsementStatus"), endorsementStatus);
    }
    public static Specification<PolicyEndorsement> hasEffectiveDate(LocalDate effectiveDate) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("effectiveDate"), effectiveDate);
    }
    public static Specification<PolicyEndorsement> hasEffectiveDateFrom(LocalDate effectiveDateFrom) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("effectiveDate"), effectiveDateFrom);
    }
    public static Specification<PolicyEndorsement> hasEffectiveDateTo(LocalDate effectiveDateTo) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.lessThan(root.get("effectiveDate"), effectiveDateTo);
    }
    public static Specification<PolicyEndorsement> hasRecordedAtFrom(LocalDateTime  recordedAtFrom) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("recordedAt"), recordedAtFrom);
    }
    public static Specification<PolicyEndorsement> hasRecordedAtTo(LocalDateTime recordedAtTo) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.lessThan(root.get("recordedAt"), recordedAtTo);
    }
    public static Specification<PolicyEndorsement> hasCreatedAtFrom(LocalDateTime createdAtFrom) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("createdAt"), createdAtFrom);
    }
    public static Specification<PolicyEndorsement> hasCreatedAtTo(LocalDateTime createdAtTo) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.lessThan(root.get("createdAt"), createdAtTo);
    }
}
