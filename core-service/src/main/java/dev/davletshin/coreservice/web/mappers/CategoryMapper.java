package dev.davletshin.coreservice.web.mappers;

import dev.davletshin.coreservice.domain.model.Category;
import dev.davletshin.coreservice.web.dto.CategoryDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper extends Mappable<Category, CategoryDTO> {
    List<CategoryDTO> toDto(List<Category> categories);
}
