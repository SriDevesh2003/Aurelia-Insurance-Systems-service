package com.insurance.aurelia_system.pms.specification;

import com.insurance.aurelia_system.pms.entity.PolicyMember;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.util.UUID;

public class PolicyMemberSpecification {

    public static Specification<PolicyMember> hasPolicyId(UUID policyId){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("policyId"), policyId);
    }
    public static Specification<PolicyMember> hasMemberId(UUID memberId){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("memberId"), memberId);
    }
    public static Specification<PolicyMember> hasCoverageStatus(String coverageStatus){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("coverageStatus"), coverageStatus);
    }

    public static Specification<PolicyMember> hasCreatedAt(LocalDateTime createdAt){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("createdAt"), createdAt);
    }
    public static Specification<PolicyMember> hasCreatedAtFrom(LocalDateTime createdAtFrom){
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("createdAt"), createdAtFrom);
    }
    public static Specification<PolicyMember> hasCreatedAtTo(LocalDateTime createdAtTo){
        return (root, query, criteriaBuilder) -> criteriaBuilder.lessThan(root.get("createdAt"), createdAtTo);
    }

    public static Specification<PolicyMember> hasUpdatedAt(LocalDateTime updatedAt){
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("updatedAt"), updatedAt);
    }
    public static Specification<PolicyMember> hasUpdatedAtFrom(LocalDateTime updatedAtFrom){
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("updatedAt"),updatedAtFrom);
    }
    public static Specification<PolicyMember> hasUpdatedAtTo(LocalDateTime updatedAtTo){
        return (root, query, criteriaBuilder) -> criteriaBuilder.lessThan(root.get("updatedAt"), updatedAtTo);
    }

}
