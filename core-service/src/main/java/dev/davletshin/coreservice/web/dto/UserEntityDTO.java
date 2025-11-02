package dev.davletshin.coreservice.web.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class UserEntityDTO {
    private UUID id;

    private String lastName;
    private String firstName;
    private BigDecimal balance;
}
