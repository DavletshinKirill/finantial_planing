package dev.davletshin.coreservice.service.query.impl;

import dev.davletshin.coreservice.domain.exception.ResourceNotFoundException;
import dev.davletshin.coreservice.domain.model.UserEntity;
import dev.davletshin.coreservice.repository.UserEntityRepository;
import dev.davletshin.coreservice.service.query.BaseService;
import dev.davletshin.coreservice.web.dto.UserEntityDTO;
import dev.davletshin.coreservice.web.mappers.UserEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserEntityQueryService implements BaseService<UserEntityDTO> {

    private final UserEntityRepository userEntityRepository;
    private final UserEntityMapper userEntityMapper;

    @Override
    @Transactional(readOnly = true)
    public UserEntityDTO getById(UUID id) {
        UserEntity user = userEntityRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User by id not found exception"));
        return userEntityMapper.toDTO(user);
    }
}
