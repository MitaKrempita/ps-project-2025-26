package org.raflab.adventures_service.repository;

import org.raflab.adventures_service.model.Adventure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdventureRepository extends JpaRepository<Adventure, Long> {
    List<Adventure> findByDifficultyLevel(String difficultyLevel);
}
