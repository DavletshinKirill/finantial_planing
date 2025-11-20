package dev.davletshin.eventhandler.domain.event;


import dev.davletshin.eventhandler.domain.aggregate.Aggregate;

public interface Event {
    void apply(Aggregate aggregate);
}
