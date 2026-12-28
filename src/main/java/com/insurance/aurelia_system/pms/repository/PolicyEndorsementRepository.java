package com.insurance.aurelia_system.pms.repository;

import com.insurance.aurelia_system.pms.entity.PolicyEndorsement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface PolicyEndorsementRepository extends JpaRepository<PolicyEndorsement, UUID>,
        JpaSpecificationExecutor<PolicyEndorsement> {

}

