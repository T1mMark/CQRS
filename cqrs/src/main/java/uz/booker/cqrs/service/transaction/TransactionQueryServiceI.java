package uz.booker.cqrs.service.transaction;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.booker.cqrs.domain.exception.ResourceNotFoundException;
import uz.booker.cqrs.domain.model.Client;
import uz.booker.cqrs.domain.model.Transaction;
import uz.booker.cqrs.repository.ClientRepository;
import uz.booker.cqrs.repository.TransactionRepository;
import uz.booker.cqrs.service.client.ClientQueryService;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionQueryServiceI implements TransactionQueryService {

    private final TransactionRepository repository;

    @Override
    public Transaction getById(UUID id) {
        return repository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);
    }
}
