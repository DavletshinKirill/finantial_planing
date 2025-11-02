package dev.davletshin.coreservice.web.dto;

import dev.davletshin.coreservice.domain.model.TransactionType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class TransactionDTO {
    private UUID id;

    private BigDecimal price;

    private LocalDateTime transactionDate;

    private TransactionType categoryType;

    private String description;

    private CategoryDTO category;

    private PurposeDTO purpose;
}
