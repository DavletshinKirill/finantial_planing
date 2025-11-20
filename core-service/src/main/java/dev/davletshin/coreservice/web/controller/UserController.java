package dev.davletshin.coreservice.web.controller;

import dev.davletshin.coreservice.service.query.impl.UserEntityQueryService;
import dev.davletshin.coreservice.web.dto.UserEntityDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("api/v1/user")
@RequiredArgsConstructor
@Tag(name = "User Controller", description = "User API")
public class UserController {

    private final UserEntityQueryService userEntityService;

    @Operation(summary = "Get User By Id")
    @GetMapping(value = "get/{id}")
    public UserEntityDTO getUser(@PathVariable("id") UUID userUUID) {
        return userEntityService.getById(userUUID);
    }
}
