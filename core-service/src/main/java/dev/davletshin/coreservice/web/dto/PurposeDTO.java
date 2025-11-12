package dev.davletshin.coreservice.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class PurposeDTO {
    private UUID id;
    private String title;
    private BigDecimal currentAmount;
    private BigDecimal awaitedAmount;
    private LocalDateTime achieveTime;
}
