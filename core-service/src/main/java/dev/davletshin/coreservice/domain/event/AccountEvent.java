package dev.davletshin.coreservice.domain.event;


import dev.davletshin.coreservice.domain.aggregate.Aggregate;
import dev.davletshin.coreservice.domain.model.UserEntity;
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
