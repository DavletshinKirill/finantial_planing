package dev.davletshin.coreservice.web.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.UUID;

@Data
public class CategoryDTO {
    private UUID id;

    private String title;
}
