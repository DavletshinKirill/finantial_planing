package dev.davletshin.eventhandler.domain.event;

import dev.davletshin.eventhandler.domain.aggregate.Aggregate;
import dev.davletshin.eventhandler.domain.model.Category;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class CategoryEvent extends AbstractEvent {

    public CategoryEvent(
            final Category payload,
            final EventType eventType
    ) {
        super(eventType, payload);
    }

    @Override
    public void apply(Aggregate aggregate) {
    }
}
