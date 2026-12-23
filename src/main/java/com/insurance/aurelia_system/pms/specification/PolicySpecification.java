package com.insurance.aurelia_system.pms.specification;

import com.insurance.aurelia_system.pms.entity.Policy;
import org.springframework.data.jpa.domain.Specification;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.UUID;

public class PolicySpecification {

    public static Specification<Policy> hasPolicyStatus(String status){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("policyStatus"), status);
    }

    public static Specification<Policy> hasCustomerId(UUID customerId){
        return(root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("customerId"), customerId);
    }

    public static Specification<Policy> hasPlanId(UUID planId){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("planId"), planId);
    }

    public static Specification<Policy> hasUpdatedAt(LocalDateTime updatedAt){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("updatedAt"), updatedAt);
    }
    public static Specification<Policy> hasUpdatedAtFrom(LocalDateTime updatedAtFrom){
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("updatedAt"), updatedAtFrom);
    }
    public static Specification<Policy> hasUpdatedAtTo(LocalDateTime updatedAtTo){
        return (root, query, criteriaBuilder) -> criteriaBuilder.lessThan(root.get("updatedAt"), updatedAtTo);
    }

    public static Specification<Policy> hasCreatedAt(LocalDateTime createdAt){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("createdAt"), createdAt);
    }
    public static Specification<Policy> hasCreatedAtFrom(LocalDateTime createdAtFrom){
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("createdAt"), createdAtFrom);
    }
    public static Specification<Policy> hasCreatedAtTo(LocalDateTime createdAtTo){
        return (root, query, criteriaBuilder) -> criteriaBuilder.lessThan(root.get("createdAt"), createdAtTo);
    }
}
