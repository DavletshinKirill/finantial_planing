package dev.davletshin.coreservice.service.query.impl;

import dev.davletshin.coreservice.domain.exception.ResourceNotFoundException;
import dev.davletshin.coreservice.domain.model.Category;
import dev.davletshin.coreservice.repository.CategoryRepository;
import dev.davletshin.coreservice.service.query.BaseService;
import dev.davletshin.coreservice.service.query.GetListPage;
import dev.davletshin.coreservice.web.dto.CategoryDTO;
import dev.davletshin.coreservice.web.mappers.CategoryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryQueryService implements BaseService<CategoryDTO>, GetListPage<CategoryDTO> {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    @Transactional(readOnly = true)
    public CategoryDTO getById(UUID id) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category by id not found exception"));
        return categoryMapper.toDTO(category);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryDTO> getDtoLIst(int offset, int limit) {
        Pageable pageable = PageRequest.of(offset, limit);
        Page<Category> categories = categoryRepository.findAll(pageable);
        return categories.hasContent() ? new ArrayList<>(categoryMapper.toDto(categories.getContent())) : Collections.emptyList();
    }
}
