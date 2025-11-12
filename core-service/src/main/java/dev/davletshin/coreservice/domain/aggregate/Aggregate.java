package dev.davletshin.coreservice.domain.aggregate;

import lombok.Data;

import java.util.UUID;

@Data
public abstract  class Aggregate {
    private UUID id;
}
