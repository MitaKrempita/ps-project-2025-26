package org.raflab.guides_service.repository;

import org.raflab.guides_service.model.Certification;
import org.raflab.guides_service.model.Guide;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CertificationRepository extends JpaRepository<Certification, Long> {
}