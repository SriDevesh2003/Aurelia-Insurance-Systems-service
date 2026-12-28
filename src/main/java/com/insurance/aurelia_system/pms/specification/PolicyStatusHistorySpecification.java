package com.insurance.aurelia_system.pms.specification;

import com.insurance.aurelia_system.pms.entity.PolicyStatusHistory;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class PolicyStatusHistorySpecification {

    public static Specification<PolicyStatusHistory> hasPolicyId(UUID policyId) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("policyId"), policyId);
    }
    public static Specification<PolicyStatusHistory> hasPreviousStatus(String previousStatus){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("previousStatus"), previousStatus);
    }
    public static  Specification<PolicyStatusHistory> hasNewStatus(String newStatus){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("newStatus"), newStatus);
    }
    public static Specification<PolicyStatusHistory> hasChangedBy(String changedBy){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("changedBy"), changedBy);
    }
    public static Specification<PolicyStatusHistory> hasEffectiveDate(LocalDate effectiveDate){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("effectiveDate"), effectiveDate);
    }
    public static Specification<PolicyStatusHistory> hasEffectiveDateFrom(LocalDate effectiveDateFrom){
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("effectiveDate"), effectiveDateFrom);
    }
    public static Specification<PolicyStatusHistory> hasEffectiveDateTo(LocalDate effectiveDateTo){
        return (root, query, criteriaBuilder) -> criteriaBuilder.lessThan(root.get("effectiveDate"), effectiveDateTo);
    }
    public static Specification<PolicyStatusHistory> hasChangedAtFrom(LocalDateTime  changedAtFrom){
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("changedAt"), changedAtFrom);
    }
    public static Specification<PolicyStatusHistory> hasChangedAtTo(LocalDateTime changedAtTo){
        return (root, query, criteriaBuilder) -> criteriaBuilder.lessThan(root.get("changedAt"), changedAtTo);
    }
}
