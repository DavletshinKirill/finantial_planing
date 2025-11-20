package dev.davletshin.eventhandler.service.impl;

import dev.davletshin.eventhandler.domain.model.UserEntity;
import dev.davletshin.eventhandler.repository.UserEntityRepository;
import dev.davletshin.eventhandler.service.CRUDService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService implements CRUDService<UserEntity> {

    private final UserEntityRepository userEntityRepository;

    @Override
    public UserEntity createAndUpdate(UserEntity entity) {
        return userEntityRepository.save(entity);
    }

    @Override
    public void delete(UserEntity entity) {
        userEntityRepository.deleteById(entity.getId());
    }
}
