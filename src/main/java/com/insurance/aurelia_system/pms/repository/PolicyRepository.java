package com.insurance.aurelia_system.pms.repository;

import com.insurance.aurelia_system.pms.entity.Policy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface PolicyRepository extends JpaRepository<Policy, UUID>, JpaSpecificationExecutor<Policy> {

    //Used optional to return null when there are no values.


    Page<Policy> findAll(Specification<Policy> specification, Pageable pageable);

    Optional<Policy> findByPolicyNumber(String policyNumber);
}
