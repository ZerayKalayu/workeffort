package com.malam.workeffort.repository.workeffort;

import com.malam.workeffort.entity.workeffort.WorkEffort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkEffortRepository extends JpaRepository<WorkEffort, Long> {
}