package com.LibraryManagementSystem.repositary;

import com.LibraryManagementSystem.model.SubscriptionPlan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubscriptionPlanRepositary extends JpaRepository<SubscriptionPlan,Long> {

    Boolean existsByPlanCode(String  planCode);
    SubscriptionPlan findByPlanCode(String  planCode);

}
