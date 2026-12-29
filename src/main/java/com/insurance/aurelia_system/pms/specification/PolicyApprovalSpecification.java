package com.insurance.aurelia_system.pms.specification;

import com.insurance.aurelia_system.pms.entity.PolicyApproval;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.util.UUID;

public class PolicyApprovalSpecification {

    public static Specification<PolicyApproval> hasPolicyId(UUID policyId) {
        return (root, query, cb) ->
                cb.equal(root.get("policyId"), policyId);
    }

    public static Specification<PolicyApproval> hasApproverEmployeeCode(String approverEmployeeCode) {
        return (root, query, cb) ->
                cb.equal(root.get("approverEmployeeCode"), approverEmployeeCode);
    }

    public static Specification<PolicyApproval> hasApprovalStatus(String approvalStatus) {
        return (root, query, cb) ->
                cb.equal(root.get("approvalStatus"), approvalStatus);
    }

    public static Specification<PolicyApproval> hasActionAtFrom(LocalDateTime actionAtFrom) {
        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(root.get("actionAt"), actionAtFrom);
    }

    public static Specification<PolicyApproval> hasActionAtTo(LocalDateTime actionAtTo) {
        return (root, query, cb) ->
                cb.lessThan(root.get("actionAt"), actionAtTo);
    }
}
