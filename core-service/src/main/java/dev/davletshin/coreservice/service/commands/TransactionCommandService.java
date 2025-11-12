package dev.davletshin.coreservice.service.commands;

import dev.davletshin.coreservice.domain.event.EventType;
import dev.davletshin.coreservice.domain.event.TransactionEvent;
import dev.davletshin.coreservice.service.commands.event.EventService;
import dev.davletshin.coreservice.web.dto.TransactionDTO;
import dev.davletshin.coreservice.web.mappers.TransactionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionCommandService implements CommandService<TransactionDTO> {

    private final EventService eventService;
    private final TransactionMapper transactionMapper;

    @Override
    public void create(TransactionDTO object, EventType eventType) {
        TransactionEvent transactionEvent = new TransactionEvent(transactionMapper.toEntity(object), eventType);
        eventService.create(transactionEvent);
    }
}
