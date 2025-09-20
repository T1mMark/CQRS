package uz.booker.cqrs.web.dto.mapper;

import org.mapstruct.Mapper;
import uz.booker.cqrs.domain.model.Transaction;
import uz.booker.cqrs.web.dto.TransactionDto;

@Mapper(componentModel = "spring")
public interface TransactionMapper extends Mappable<Transaction, TransactionDto>{
}
