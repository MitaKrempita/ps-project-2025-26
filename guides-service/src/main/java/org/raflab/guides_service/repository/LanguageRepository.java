package org.raflab.guides_service.repository;

import org.raflab.guides_service.model.Guide;
import org.raflab.guides_service.model.Language;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LanguageRepository extends JpaRepository<Language, Long> {
}