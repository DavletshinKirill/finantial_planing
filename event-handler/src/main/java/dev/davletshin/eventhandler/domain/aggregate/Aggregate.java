package dev.davletshin.eventhandler.domain.aggregate;

import lombok.Data;

import java.util.UUID;

@Data
public abstract  class Aggregate {
    private UUID id;
}
