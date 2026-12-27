package com.insurance.aurelia_system.pms.specification;

import com.insurance.aurelia_system.pms.entity.InsurancePlan;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class InsurancePlanSpecification {

    public static Specification<InsurancePlan> hasPlanCode(String planCode) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(criteriaBuilder.lower(root.get("planCode")), planCode.toLowerCase());
    }
    public static Specification<InsurancePlan> hasPlanType(String planType) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("planType"), planType);
    }
    public static Specification<InsurancePlan> hasPlanStatus(String planStatus) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("planStatus"), planStatus);
    }
    public static Specification<InsurancePlan> hasCreatedAt(LocalDateTime createdAt) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("createdAt"), createdAt);
    }
    public static Specification<InsurancePlan> hasCreatedAtFrom(LocalDateTime createdAtFrom) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("createdAt"), createdAtFrom);
    }
    public static Specification<InsurancePlan> hasCreatedAtTo(LocalDateTime createdAtTo) {
        return (root,  query, criteriaBuilder) -> criteriaBuilder.lessThan(root.get("createdAt"), createdAtTo);
    }
    public static Specification<InsurancePlan> hasUpdatedAt(LocalDateTime updatedAt) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("updatedAt"), updatedAt);
    }
    public static Specification<InsurancePlan> hasUpdatedAtFrom(LocalDateTime updatedAtFrom) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("updatedAt"), updatedAtFrom);
    }
    public static Specification<InsurancePlan> hasUpdatedAtTo(LocalDateTime updatedAtTo) {
        return (root,   query, criteriaBuilder) -> criteriaBuilder.lessThan(root.get("updatedAt"), updatedAtTo);
    }
}
