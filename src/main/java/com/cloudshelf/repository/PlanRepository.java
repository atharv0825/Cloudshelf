package com.cloudshelf.repository;

import com.cloudshelf.entity.Plan;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlanRepository extends MongoRepository<Plan, String> {
    Plan findByPlanName(String planName);
}
