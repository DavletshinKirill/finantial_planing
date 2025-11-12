package dev.davletshin.coreservice.service.commands;

import dev.davletshin.coreservice.domain.event.AccountEvent;
import dev.davletshin.coreservice.domain.event.EventType;
import dev.davletshin.coreservice.service.commands.event.EventService;
import dev.davletshin.coreservice.web.dto.UserEntityDTO;
import dev.davletshin.coreservice.web.mappers.UserEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserEntityCommandService implements CommandService<UserEntityDTO> {

    private final EventService eventService;
    private final UserEntityMapper userEntityMapper;

    @Override
    public void create(UserEntityDTO object, EventType eventType) {
        AccountEvent accountEvent = new AccountEvent(userEntityMapper.toEntity(object), eventType);
        eventService.create(accountEvent);
    }
}
