package uz.booker.cqrs.service.transaction;

import uz.booker.cqrs.domain.model.Transaction;
import uz.booker.cqrs.service.QueryService;

public interface TransactionQueryService extends QueryService<Transaction> {
}
