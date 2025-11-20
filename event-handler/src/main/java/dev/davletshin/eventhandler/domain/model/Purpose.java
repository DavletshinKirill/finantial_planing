package dev.davletshin.eventhandler.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "purposes")
@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Purpose implements DatabaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "purpose_id_uuid")
    private UUID id;

    private String title;

    @Column(name = "current_amount")
    private BigDecimal currentAmount;
    @Column(name = "awaited_amount")
    private BigDecimal awaitedAmount;

    @Column(name = "time_to_achieve")
    private LocalDateTime achieveTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;
}
