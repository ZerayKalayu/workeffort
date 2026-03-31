package com.malam.workeffort.repository.workrequirement;

import com.malam.workeffort.entity.workrequirement.RequirementType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RequirementTypeRepository extends JpaRepository<RequirementType, Long> {
}
