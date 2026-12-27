package com.insurance.aurelia_system.pms.repository;

import com.insurance.aurelia_system.pms.entity.InsurancePlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface InsurancePlanRepository extends JpaRepository<InsurancePlan, UUID>, JpaSpecificationExecutor<InsurancePlan> {

}
