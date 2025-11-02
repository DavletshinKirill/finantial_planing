package dev.davletshin.coreservice.service;

import java.util.UUID;

public interface BaseService<T> {
    T getById(final UUID id);
}
