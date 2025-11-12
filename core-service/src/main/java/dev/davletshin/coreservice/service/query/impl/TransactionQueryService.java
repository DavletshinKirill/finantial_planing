package dev.davletshin.coreservice.service.query.impl;

import dev.davletshin.coreservice.domain.exception.ResourceNotFoundException;
import dev.davletshin.coreservice.domain.model.Transaction;
import dev.davletshin.coreservice.repository.TransactionRepository;
import dev.davletshin.coreservice.service.query.GetListPageable;
import dev.davletshin.coreservice.service.query.BaseService;
import dev.davletshin.coreservice.web.dto.TransactionDTO;
import dev.davletshin.coreservice.web.mappers.TransactionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionQueryService implements BaseService<TransactionDTO>, GetListPageable<TransactionDTO> {

    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;

    @Override
    @Transactional(readOnly = true)
    public TransactionDTO getById(UUID id) {
        Transaction transaction = transactionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Statement by id not found exception"));
        return transactionMapper.toDTO(transaction);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransactionDTO> getByRelativeId(UUID relativeId, int offset, int limit) {
        Pageable pageable = PageRequest.of(offset, limit);
        Page<Transaction> transactions = transactionRepository.findByPurposeId(relativeId, pageable);
        return transactions.hasContent() ? new ArrayList<>(transactionMapper.toDto(transactions.getContent())) : Collections.emptyList();
    }
}
