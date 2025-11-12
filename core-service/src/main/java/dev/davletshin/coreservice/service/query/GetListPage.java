package dev.davletshin.coreservice.service.query;

import dev.davletshin.coreservice.web.dto.CategoryDTO;

import java.util.List;

public interface GetListPage<T> {
    List<T> getDtoLIst(int offset, int limit);
}
