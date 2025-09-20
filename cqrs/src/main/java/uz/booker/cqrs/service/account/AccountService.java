package uz.booker.cqrs.service.account;

import uz.booker.cqrs.domain.model.Account;
import uz.booker.cqrs.service.CommandService;
import uz.booker.cqrs.service.QueryService;

public interface AccountService
        extends QueryService<Account>, CommandService<Account> {



}
