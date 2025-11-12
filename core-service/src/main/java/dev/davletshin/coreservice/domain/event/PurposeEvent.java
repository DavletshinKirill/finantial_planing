package dev.davletshin.coreservice.domain.event;

import dev.davletshin.coreservice.domain.aggregate.Aggregate;
import dev.davletshin.coreservice.domain.model.Purpose;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class PurposeEvent extends AbstractEvent{

    public PurposeEvent(
            final Purpose payload,
            final EventType eventType
    ) {
        super(eventType, payload);
    }

    @Override
    public void apply(
            final Aggregate aggregate
    ) {
    }
}
