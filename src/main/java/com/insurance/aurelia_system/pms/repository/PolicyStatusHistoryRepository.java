package com.insurance.aurelia_system.pms.repository;

import com.insurance.aurelia_system.pms.entity.PolicyStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface PolicyStatusHistoryRepository extends JpaRepository<PolicyStatusHistory, UUID>,
        JpaSpecificationExecutor<PolicyStatusHistory> {

}
