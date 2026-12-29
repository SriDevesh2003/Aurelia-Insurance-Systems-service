package com.insurance.aurelia_system.pms.repository;

import com.insurance.aurelia_system.pms.entity.PolicyApproval;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface PolicyApprovalRepository extends JpaRepository<PolicyApproval, UUID>, JpaSpecificationExecutor<PolicyApproval> {
}
