package dev.davletshin.coreservice.service.commands;

import dev.davletshin.coreservice.domain.event.EventType;
import dev.davletshin.coreservice.domain.event.PurposeEvent;
import dev.davletshin.coreservice.service.commands.event.EventService;
import dev.davletshin.coreservice.web.dto.PurposeDTO;
import dev.davletshin.coreservice.web.mappers.PurposeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PurposeCommandService implements CommandService<PurposeDTO> {

    private final EventService eventService;
    private final PurposeMapper purposeMapper;

    @Override
    public void create(PurposeDTO object, EventType eventType) {
        PurposeEvent purposeEvent = new PurposeEvent(purposeMapper.toEntity(object), eventType);
        eventService.create(purposeEvent);
    }
}
