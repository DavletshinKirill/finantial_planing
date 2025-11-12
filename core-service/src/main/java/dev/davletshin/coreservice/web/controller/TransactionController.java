package dev.davletshin.coreservice.web.controller;

import dev.davletshin.coreservice.domain.event.EventType;
import dev.davletshin.coreservice.service.commands.TransactionCommandService;
import dev.davletshin.coreservice.service.query.impl.TransactionQueryService;
import dev.davletshin.coreservice.web.dto.PurposeDTO;
import dev.davletshin.coreservice.web.dto.TransactionDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/transaction")
@RequiredArgsConstructor
@Tag(name = "Transaction Controller", description = "Transaction API")
public class TransactionController {
    private final TransactionQueryService transactionService;
    private final TransactionCommandService transactionCommandService;

    @Operation(summary = "Get Transaction By Id")
    @GetMapping(value = "get/{id}")
    public TransactionDTO getTransaction(@PathVariable("id") UUID transactionUUID) {
        return transactionService.getById(transactionUUID);
    }

    @Operation(summary = "Get Transaction By Purpose Id")
    @GetMapping(value = "get/transactions/{id}")
    public List<TransactionDTO> getTransactionByPurpose(
            @PathVariable("id") UUID purposeUUID,
            @RequestParam(defaultValue = "0") int offset,
            @RequestParam(defaultValue = "5") int limit
    ) {
        return transactionService.getByRelativeId(purposeUUID, offset, limit);
    }

    @Operation(summary = "Create Transaction")
    @PostMapping
    public void create(@RequestBody final TransactionDTO dto) {
        transactionCommandService.create(dto, EventType.TRANSACTION_CREATE);
    }
}
