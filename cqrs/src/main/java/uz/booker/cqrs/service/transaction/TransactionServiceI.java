package uz.booker.cqrs.service.transaction;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.booker.cqrs.domain.model.Transaction;


import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionServiceI implements TransactionService {

    private final TransactionQueryService queryService;

    private final TransactionCommandService commandService;

    @Override
    public void create(Transaction object) {
        this.commandService.create(object);
    }

    @Override
    public Transaction getById(UUID id) {
        return this.queryService.getById(id);
    }
}
