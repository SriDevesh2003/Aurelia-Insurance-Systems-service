package com.insurance.aurelia_system.pms.repository;

import com.insurance.aurelia_system.pms.entity.EndorsementMemberChange;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface EndorsementMemberChangeRepository extends JpaRepository<EndorsementMemberChange, UUID>,
        JpaSpecificationExecutor<EndorsementMemberChange> {
}
