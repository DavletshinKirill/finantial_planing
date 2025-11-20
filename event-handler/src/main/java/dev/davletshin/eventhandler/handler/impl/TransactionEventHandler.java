package dev.davletshin.eventhandler.handler.impl;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import dev.davletshin.eventhandler.domain.event.TransactionEvent;
import dev.davletshin.eventhandler.domain.model.Transaction;
import dev.davletshin.eventhandler.handler.EventHandler;
import dev.davletshin.eventhandler.service.impl.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component("TRANSACTION_EVENT")
@RequiredArgsConstructor
public class TransactionEventHandler implements EventHandler {

    private final TransactionService transactionService;
    private final Gson gson;

    @Override
    public void createAndUpdate(JsonObject object, Acknowledgment acknowledgment) {
        Transaction transaction = parseTransaction(object);
        transactionService.createAndUpdate(transaction);
        acknowledgment.acknowledge();
    }

    @Override
    public void delete(JsonObject object, Acknowledgment acknowledgment) {
        Transaction transaction  = parseTransaction(object);
        transactionService.delete(transaction);
        acknowledgment.acknowledge();
    }

    private Transaction parseTransaction(JsonObject object)
    {
        TransactionEvent event = gson.fromJson(
                object,
                TransactionEvent.class
        );

        return gson.fromJson(
                event.getPayload().toString(),
                Transaction.class
        );
    }
}
