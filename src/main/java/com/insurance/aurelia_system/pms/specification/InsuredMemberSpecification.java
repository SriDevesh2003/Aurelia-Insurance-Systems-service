package com.insurance.aurelia_system.pms.specification;

import com.insurance.aurelia_system.pms.entity.InsuredMember;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.util.UUID;

public class InsuredMemberSpecification {

    public static Specification<InsuredMember> hasMemberId(UUID memberId) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("memberId"), memberId);
    }
    public static Specification<InsuredMember> hasCustomerId(UUID customerId) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("customerId"), customerId);
    }
    public static Specification<InsuredMember> hasMemberStatus(String memberStatus) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("memberStatus"), memberStatus);
    }
    public static Specification<InsuredMember> hasCreatedAt(LocalDateTime createdAt) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("createdAt"), createdAt);
    }
    public static Specification<InsuredMember> hasCreatedAtFrom(LocalDateTime createdAtFrom) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("createdAt"), createdAtFrom);
    }
    public static Specification<InsuredMember> hasCreatedAtTo(LocalDateTime createdAtTo) {
        return (root, query, criteriaBuilder) ->  criteriaBuilder.lessThan(root.get("createdAt"), createdAtTo);
    }
    public static Specification<InsuredMember> hasUpdatedAt(LocalDateTime updatedAt) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("updatedAt"), updatedAt);
    }
    public static Specification<InsuredMember> hasUpdatedAtFrom(LocalDateTime updatedAtFrom){
        return (root, query, criteriaBuilder) -> criteriaBuilder.greaterThanOrEqualTo(root.get("updatedAt"), updatedAtFrom);
    }
    public static Specification<InsuredMember> hasUpdatedAtTo(LocalDateTime updatedAtTo){
        return (root, query, criteriaBuilder) -> criteriaBuilder.lessThan(root.get("updatedAt"), updatedAtTo);
    }
}
