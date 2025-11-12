package dev.davletshin.coreservice.service.commands;

import dev.davletshin.coreservice.domain.event.CategoryEvent;
import dev.davletshin.coreservice.domain.event.EventType;
import dev.davletshin.coreservice.service.commands.event.EventService;
import dev.davletshin.coreservice.web.dto.CategoryDTO;
import dev.davletshin.coreservice.web.mappers.CategoryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryCommandService implements CommandService<CategoryDTO> {

    private final EventService eventService;
    private final CategoryMapper categoryMapper;

    @Override
    public void create(CategoryDTO object, EventType eventType) {
        CategoryEvent categoryEvent = new CategoryEvent(categoryMapper.toEntity(object), eventType);
        eventService.create(categoryEvent);
    }
}
