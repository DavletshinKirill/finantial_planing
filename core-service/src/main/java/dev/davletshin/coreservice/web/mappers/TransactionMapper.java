package dev.davletshin.coreservice.web.mappers;

import dev.davletshin.coreservice.domain.model.Transaction;
import dev.davletshin.coreservice.web.dto.TransactionDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class, PurposeMapper.class})
public interface TransactionMapper extends Mappable<Transaction, TransactionDTO> {
    List<TransactionDTO> toDto(List<Transaction> transactions);
}
