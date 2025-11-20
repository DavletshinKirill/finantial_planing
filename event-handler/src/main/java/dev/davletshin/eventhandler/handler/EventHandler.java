package dev.davletshin.eventhandler.handler;

import com.google.gson.JsonObject;
import org.springframework.kafka.support.Acknowledgment;

public interface EventHandler {
    void createAndUpdate(JsonObject object, Acknowledgment acknowledgment);
    void delete(JsonObject object, Acknowledgment acknowledgment);
}
