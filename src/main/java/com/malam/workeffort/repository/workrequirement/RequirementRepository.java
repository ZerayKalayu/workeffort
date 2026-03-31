package com.malam.workeffort.repository.workrequirement;


import com.malam.workeffort.entity.workrequirement.Requirement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RequirementRepository extends JpaRepository<Requirement, Long> {
}
