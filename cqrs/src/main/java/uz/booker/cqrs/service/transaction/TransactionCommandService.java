package uz.booker.cqrs.service.transaction;

import uz.booker.cqrs.domain.model.Transaction;
import uz.booker.cqrs.service.CommandService;

public interface TransactionCommandService extends CommandService<Transaction> {
}
