package com.insurance.aurelia_system.pms.repository;

import com.insurance.aurelia_system.pms.entity.PolicyMember;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface PolicyMemberRepository extends JpaRepository<PolicyMember, UUID>,
        JpaSpecificationExecutor<PolicyMember> {

    //Spring JpaSpecificationExecutor already provides us the below method as we inherit it.
    // It comes with Page<T>, T is the entity we configured in the corresponding repository file.
    Page<PolicyMember> findAll(Specification<PolicyMember> specification, Pageable pageable);
}
