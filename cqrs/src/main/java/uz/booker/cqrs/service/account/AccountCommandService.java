package uz.booker.cqrs.service.account;

import uz.booker.cqrs.domain.model.Account;
import uz.booker.cqrs.service.CommandService;

public interface AccountCommandService extends CommandService<Account> {
}
