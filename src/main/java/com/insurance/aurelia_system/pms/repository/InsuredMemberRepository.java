package com.insurance.aurelia_system.pms.repository;

import com.insurance.aurelia_system.pms.entity.InsuredMember;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface InsuredMemberRepository extends JpaRepository<InsuredMember, UUID>, JpaSpecificationExecutor<InsuredMember> {


    Page<InsuredMember> findAll(Specification<InsuredMember> specification, Pageable pageable);
}
