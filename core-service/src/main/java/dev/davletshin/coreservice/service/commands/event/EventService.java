package dev.davletshin.coreservice.service.commands.event;

import dev.davletshin.coreservice.domain.event.AbstractEvent;

public interface EventService {
    void create(AbstractEvent event);
}
