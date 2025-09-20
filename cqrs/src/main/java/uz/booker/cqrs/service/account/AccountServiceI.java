package uz.booker.cqrs.service.account;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.booker.cqrs.domain.model.Account;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountServiceI implements AccountService {

    private final AccountQueryService queryService;

    private final AccountCommandService commandService;

    @Override
    public void create(Account object) {
        this.commandService.create(object);
    }

    @Override
    public Account getById(UUID id) {
        return this.queryService.getById(id);
    }
}
