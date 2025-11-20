package dev.davletshin.eventhandler.service;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.davletshin.eventhandler.domain.event.EventType;
import dev.davletshin.eventhandler.handler.EventHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class DebeziumEventConsumer implements CDCEventConsumer {

    private final Map<String, EventHandler> factories;

    @Override
    @KafkaListener(topics = "events", groupId = "${kafka.group-id}")
    public void process(String payload, Acknowledgment acknowledgment) {
        try {
            log.info("Received message: {}", payload);
            JsonObject json = JsonParser.parseString(payload)
                    .getAsJsonObject()
                    .get("payload")
                    .getAsJsonObject();
            String type = json.get("type")
                    .getAsString();

            EventType eventType = EventType.valueOf(type);
            EventHandler handler = factories.get(eventType.getComponent());
            if(eventType.getEvent().contains("DELETE"))
                handler.delete(json, acknowledgment);
            else
                handler.createAndUpdate(json, acknowledgment);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
