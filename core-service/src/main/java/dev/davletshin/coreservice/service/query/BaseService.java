package dev.davletshin.coreservice.service.query;

import java.util.UUID;

public interface BaseService<T> {
    T getById(final UUID id);
}
