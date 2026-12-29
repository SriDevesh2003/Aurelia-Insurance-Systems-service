package com.insurance.aurelia_system.pms.specification;

import com.insurance.aurelia_system.pms.entity.PlanBenefit;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.util.UUID;

public class PlanBenefitSpecification {

    public static Specification<PlanBenefit> hasPlanId(UUID planId) {
        return (root, query, cb) ->
                cb.equal(root.get("planId"), planId);
    }

    public static Specification<PlanBenefit> hasBenefitCode(String benefitCode) {
        return (root, query, cb) ->
                cb.equal(root.get("benefitCode"), benefitCode);
    }

    public static Specification<PlanBenefit> hasBenefitName(String benefitName) {
        return (root, query, cb) ->
                cb.equal(root.get("benefitName"), benefitName);
    }

    public static Specification<PlanBenefit> hasCreatedAtFrom(LocalDateTime createdAtFrom) {
        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(root.get("createdAt"), createdAtFrom);
    }

    public static Specification<PlanBenefit> hasCreatedAtTo(LocalDateTime createdAtTo) {
        return (root, query, cb) ->
                cb.lessThan(root.get("createdAt"), createdAtTo);
    }
}
