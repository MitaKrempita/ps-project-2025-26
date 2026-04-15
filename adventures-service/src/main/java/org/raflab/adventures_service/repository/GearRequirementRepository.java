package org.raflab.adventures_service.repository;

import org.raflab.adventures_service.model.GearRequirement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GearRequirementRepository extends JpaRepository<GearRequirement, Long> {
}
