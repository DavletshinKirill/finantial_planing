package dev.davletshin.coreservice.repository;

import dev.davletshin.coreservice.domain.event.AbstractEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends JpaRepository<AbstractEvent, Long> {
}
