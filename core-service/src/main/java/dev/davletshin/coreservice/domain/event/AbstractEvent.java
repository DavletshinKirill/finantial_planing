package dev.davletshin.coreservice.domain.event;

import dev.davletshin.coreservice.domain.model.DatabaseEntity;
import dev.davletshin.coreservice.domain.model.UserEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;

@Table(name = "events")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class AbstractEvent implements Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "event_id_uuid")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "event_type")
    private EventType type;

    @CreationTimestamp
    private LocalDateTime timestamp;

    @JdbcTypeCode(SqlTypes.JSON)
    private DatabaseEntity payload;

    public AbstractEvent(EventType eventType, DatabaseEntity payload) {
        this.type = eventType;
        this.payload = payload;
    }
}
