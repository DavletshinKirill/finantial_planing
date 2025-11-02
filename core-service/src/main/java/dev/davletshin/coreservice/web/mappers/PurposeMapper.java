package dev.davletshin.coreservice.web.mappers;

import dev.davletshin.coreservice.domain.model.Purpose;
import dev.davletshin.coreservice.web.dto.PurposeDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PurposeMapper extends Mappable<Purpose, PurposeDTO> {
    List<PurposeDTO> toDto(List<Purpose> purposes);
}
