package dev.davletshin.eventhandler.service.impl;

import dev.davletshin.eventhandler.domain.model.Purpose;
import dev.davletshin.eventhandler.repository.PurposeRepository;
import dev.davletshin.eventhandler.service.CRUDService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PurposeService implements CRUDService<Purpose> {

    private final PurposeRepository repository;

    @Override
    public Purpose createAndUpdate(Purpose entity) {
        return repository.save(entity);
    }

    @Override
    public void delete(Purpose entity) {
        repository.deleteById(entity.getId());
    }
}
