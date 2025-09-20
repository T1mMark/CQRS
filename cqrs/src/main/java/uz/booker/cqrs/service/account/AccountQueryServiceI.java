package uz.booker.cqrs.service.account;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.booker.cqrs.domain.exception.ResourceNotFoundException;
import uz.booker.cqrs.domain.model.Account;
import uz.booker.cqrs.repository.AccountRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountQueryServiceI implements AccountQueryService {

    private final AccountRepository repository;

    @Override
    public Account getById(UUID id) {
        return repository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);
    }
}
