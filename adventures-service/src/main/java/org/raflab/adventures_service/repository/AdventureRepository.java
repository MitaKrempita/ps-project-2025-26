package org.raflab.adventures_service.repository;

import org.raflab.adventures_service.model.Adventure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdventureRepository extends JpaRepository<Adventure, Long> {
    List<Adventure> findByDifficultyLevel(String difficultyLevel);

    @Query("SELECT a FROM Adventure a LEFT JOIN a.adventureReviewsList r GROUP BY a.id HAVING AVG(r.rating) >= :minRating")
    List<Adventure> findHighlyRatedAdventures(@Param("minRating") Double minRating);

    @Query("SELECT a FROM Adventure a JOIN a.timeSlots ts WHERE ts.currentOccupancy < ts.maxParticipants")
    List<Adventure> findAvailableAdventures();
}
