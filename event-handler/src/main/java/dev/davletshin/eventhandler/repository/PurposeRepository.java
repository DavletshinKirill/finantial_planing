package dev.davletshin.eventhandler.repository;

import dev.davletshin.eventhandler.domain.model.Purpose;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PurposeRepository extends JpaRepository<Purpose, UUID> {
    Page<Purpose> findByUserId(UUID userId, Pageable pageable);
}
