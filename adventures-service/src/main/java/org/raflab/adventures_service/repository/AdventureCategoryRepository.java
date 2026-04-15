package org.raflab.adventures_service.repository;

import org.raflab.adventures_service.model.AdventureCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdventureCategoryRepository extends JpaRepository<AdventureCategory, Long> {
}
