package dev.davletshin.coreservice.web.controller;

import dev.davletshin.coreservice.domain.event.EventType;
import dev.davletshin.coreservice.service.commands.CategoryCommandService;
import dev.davletshin.coreservice.service.query.impl.CategoryQueryService;
import dev.davletshin.coreservice.web.dto.CategoryDTO;
import dev.davletshin.coreservice.web.dto.TransactionDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/category")
@RequiredArgsConstructor
@Tag(name = "Category Controller", description = "Category API")
public class CategoryController {

    private final CategoryQueryService categoryService;
    private final CategoryCommandService categoryCommandService;

    @Operation(summary = "Get Category By Id")
    @GetMapping(value = "get/{id}")
    public CategoryDTO getCategoryById(@PathVariable("id") UUID categoryUUID) {
        return categoryService.getById(categoryUUID);
    }

    @Operation(summary = "Get Category By Purpose Id")
    @GetMapping(value = "get/categories")
    public List<CategoryDTO> getCategories(
            @RequestParam(defaultValue = "0") int offset,
            @RequestParam(defaultValue = "5") int limit
    ) {
        return categoryService.getDtoLIst(offset, limit);
    }

    @Operation(summary = "Create Category")
    @PostMapping
    public void create(@RequestBody final CategoryDTO dto) {
        categoryCommandService.create(dto, EventType.CATEGORY_CREATE);
    }
}
