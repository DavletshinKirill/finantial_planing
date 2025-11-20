package dev.davletshin.eventhandler.service.impl;

import dev.davletshin.eventhandler.domain.model.Category;
import dev.davletshin.eventhandler.repository.CategoryRepository;
import dev.davletshin.eventhandler.service.CRUDService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryService implements CRUDService<Category> {

    private final CategoryRepository categoryRepository;

    @Override
    public Category createAndUpdate(Category entity) {
        return categoryRepository.save(entity);
    }

    @Override
    public void delete(Category entity) {
        categoryRepository.deleteById(entity.getId());
    }
}
