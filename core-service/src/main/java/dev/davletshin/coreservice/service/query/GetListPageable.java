package dev.davletshin.coreservice.service.query;

import java.util.List;
import java.util.UUID;

public interface GetListPageable<T> {
    List<T> getByRelativeId(UUID relativeId, int offset, int limit);
}
