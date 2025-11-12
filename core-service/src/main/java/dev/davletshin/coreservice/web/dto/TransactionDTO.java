package dev.davletshin.coreservice.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import dev.davletshin.coreservice.domain.model.TransactionType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class TransactionDTO {
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private UUID id;

    @Schema(description = "Сумма транзакции", example = "2000")
    @NotNull(message = "Сумма транзакции обязательна")
    private BigDecimal price;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDate transactionDate;

    @Schema(description = "Тип Транзакции",
            example = "EXPENSE",
            allowableValues = {"EXPENSE", "INCOME"})
    @NotNull(message = "Тип транзакции не должен быть пустым")
    private TransactionType transactionType;

    @Schema(description = "Transaction description", example = "lunch")
    private String description;

    private CategoryDTO category;

    private PurposeDTO purpose;
}
