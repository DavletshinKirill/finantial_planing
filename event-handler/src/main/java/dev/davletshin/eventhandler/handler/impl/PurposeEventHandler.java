package dev.davletshin.eventhandler.handler.impl;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import dev.davletshin.eventhandler.domain.event.PurposeEvent;
import dev.davletshin.eventhandler.domain.model.Purpose;
import dev.davletshin.eventhandler.handler.EventHandler;
import dev.davletshin.eventhandler.service.impl.PurposeService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component("PURPOSE_EVENT")
@RequiredArgsConstructor
public class PurposeEventHandler implements EventHandler {

    private final PurposeService purposeService;
    private final Gson gson;
    @Override
    public void createAndUpdate(JsonObject object, Acknowledgment acknowledgment) {
        Purpose purpose = parsePurpose(object);
        purposeService.createAndUpdate(purpose);
        acknowledgment.acknowledge();
    }

    @Override
    public void delete(JsonObject object, Acknowledgment acknowledgment) {
        Purpose purpose = parsePurpose(object);
        purposeService.delete(purpose);
        acknowledgment.acknowledge();
    }

    private Purpose parsePurpose(JsonObject object)
    {
        PurposeEvent event = gson.fromJson(
                object,
                PurposeEvent.class
        );

        return gson.fromJson(
                event.getPayload().toString(),
                Purpose.class
        );
    }
}
