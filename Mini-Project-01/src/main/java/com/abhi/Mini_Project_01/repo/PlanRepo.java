package com.abhi.Mini_Project_01.repo;

import com.abhi.Mini_Project_01.entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanRepo extends JpaRepository<Plan, Integer> {
}
