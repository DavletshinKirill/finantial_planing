package dev.davletshin.eventhandler.handler.impl;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import dev.davletshin.eventhandler.domain.event.AccountEvent;
import dev.davletshin.eventhandler.domain.model.UserEntity;
import dev.davletshin.eventhandler.handler.EventHandler;
import dev.davletshin.eventhandler.service.impl.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component("ACCOUNT_EVENT")
@RequiredArgsConstructor
public class UserEntityHandler implements EventHandler {

    private final AccountService accountService;
    private final Gson gson;

    @Override
    public void createAndUpdate(JsonObject object, Acknowledgment acknowledgment) {
        UserEntity userEntity = parseUserEntity(object);
        accountService.createAndUpdate(userEntity);
        acknowledgment.acknowledge();
    }

    @Override
    public void delete(JsonObject object, Acknowledgment acknowledgment) {
        UserEntity userEntity = parseUserEntity(object);
        accountService.delete(userEntity);
        acknowledgment.acknowledge();
    }

    private UserEntity parseUserEntity(JsonObject object)
    {
        AccountEvent event = gson.fromJson(
                object,
                AccountEvent.class
        );

        return gson.fromJson(
                event.getPayload().toString(),
                UserEntity.class
        );
    }
}
