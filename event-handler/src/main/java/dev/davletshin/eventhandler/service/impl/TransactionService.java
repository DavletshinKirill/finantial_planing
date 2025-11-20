package dev.davletshin.eventhandler.service.impl;

import dev.davletshin.eventhandler.domain.model.Transaction;
import dev.davletshin.eventhandler.repository.TransactionRepository;
import dev.davletshin.eventhandler.service.CRUDService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionService implements CRUDService<Transaction> {

    private final TransactionRepository transactionRepository;

    @Override
    public Transaction createAndUpdate(Transaction entity) {
        return transactionRepository.save(entity);
    }

    @Override
    public void delete(Transaction entity) {
        transactionRepository.deleteById(entity.getId());
    }
}
