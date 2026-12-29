package com.insurance.aurelia_system.pms.repository;

import com.insurance.aurelia_system.pms.entity.PlanBenefit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface PlanBenefitRepository extends JpaRepository<PlanBenefit, UUID>, JpaSpecificationExecutor<PlanBenefit> {

}
