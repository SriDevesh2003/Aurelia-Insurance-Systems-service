package com.insurance.aurelia_system.pms.specification;

import com.insurance.aurelia_system.pms.entity.Customer;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class CustomerSpecification {

    public static Specification<Customer> hasCustomerCode(String customerCode) {
        return (root, query, cb) ->
                cb.equal(root.get("customerCode"), customerCode);
    }

    public static Specification<Customer> hasCustomerType(String customerType) {
        return (root, query, cb) ->
                cb.equal(root.get("customerType"), customerType);
    }

    public static Specification<Customer> hasCustomerStatus(String customerStatus) {
        return (root, query, cb) ->
                cb.equal(root.get("customerStatus"), customerStatus);
    }

    public static Specification<Customer> hasCreatedAtFrom(LocalDateTime createdAtFrom) {
        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(root.get("createdAt"), createdAtFrom);
    }

    public static Specification<Customer> hasCreatedAtTo(LocalDateTime createdAtTo) {
        return (root, query, cb) ->
                cb.lessThan(root.get("createdAt"), createdAtTo);
    }

    public static Specification<Customer> hasUpdatedAtFrom(LocalDateTime updatedAtFrom) {
        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(root.get("updatedAt"), updatedAtFrom);
    }

    public static Specification<Customer> hasUpdatedAtTo(LocalDateTime updatedAtTo) {
        return (root, query, cb) ->
                cb.lessThan(root.get("updatedAt"), updatedAtTo);
    }
}
