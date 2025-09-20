package uz.booker.cqrs.service.client;

import uz.booker.cqrs.domain.model.Account;
import uz.booker.cqrs.domain.model.Client;
import uz.booker.cqrs.service.CommandService;

public interface ClientCommandService extends CommandService<Client> {
}
