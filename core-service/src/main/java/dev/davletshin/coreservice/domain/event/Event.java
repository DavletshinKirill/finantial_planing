package dev.davletshin.coreservice.domain.event;


import dev.davletshin.coreservice.domain.aggregate.Aggregate;

public interface Event {
    void apply(Aggregate aggregate);
}
