package dev.davletshin.coreservice.web.mappers;

import dev.davletshin.coreservice.domain.model.UserEntity;
import dev.davletshin.coreservice.web.dto.UserEntityDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserEntityMapper extends Mappable<UserEntity, UserEntityDTO> {
}
