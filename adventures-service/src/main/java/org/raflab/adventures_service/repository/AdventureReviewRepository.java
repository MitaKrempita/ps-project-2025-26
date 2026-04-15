package org.raflab.adventures_service.repository;

import org.raflab.adventures_service.model.AdventureReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdventureReviewRepository extends JpaRepository<AdventureReview, Long> {
}
