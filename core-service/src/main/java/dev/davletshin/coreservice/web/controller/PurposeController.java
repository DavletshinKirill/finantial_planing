package dev.davletshin.coreservice.web.controller;

import dev.davletshin.coreservice.domain.event.EventType;
import dev.davletshin.coreservice.service.commands.PurposeCommandService;
import dev.davletshin.coreservice.service.query.impl.PurposeQueryService;
import dev.davletshin.coreservice.web.dto.CategoryDTO;
import dev.davletshin.coreservice.web.dto.PurposeDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/purpose")
@RequiredArgsConstructor
@Tag(name = "Purpose Controller", description = "Purpose API")
public class PurposeController {

    private final PurposeQueryService purposeService;
    private final PurposeCommandService purposeCommandService;

    @Operation(summary = "Get Purpose By Id")
    @GetMapping(value = "get/{id}")
    public PurposeDTO getPurposes(@PathVariable("id") UUID purposeUUID) {
        return purposeService.getById(purposeUUID);
    }

    @Operation(summary = "Get Purpose By User Id")
    @GetMapping(value = "get/by_user")
    public List<PurposeDTO> getPurposesByUser(
            @RequestParam(defaultValue = "0") int offset,
            @RequestParam(defaultValue = "5") int limit
    ) {
        //UUID userId = UUID.fromString(httpSession.getAttribute(userKeyInSecurityContextHolder).toString());
        //TODO: for compile
        UUID userId = UUID.randomUUID();
        return purposeService.getByRelativeId(userId, offset, limit);
    }

    @Operation(summary = "Create Purpose")
    @PostMapping
    public void create(@RequestBody final PurposeDTO dto) {
        purposeCommandService.create(dto, EventType.PURPOSE_CREATE);
    }
}
