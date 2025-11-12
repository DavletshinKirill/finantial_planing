package dev.davletshin.coreservice.service.commands;

import dev.davletshin.coreservice.domain.event.EventType;

public interface CommandService<T> {
    void create(T object, EventType eventType);
}
