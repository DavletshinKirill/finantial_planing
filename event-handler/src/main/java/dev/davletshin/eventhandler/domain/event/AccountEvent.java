package dev.davletshin.eventhandler.domain.event;


import dev.davletshin.eventhandler.domain.aggregate.Aggregate;
import dev.davletshin.eventhandler.domain.model.UserEntity;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class AccountEvent extends AbstractEvent {

    public AccountEvent(
            final UserEntity payload,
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
