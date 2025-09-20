package uz.booker.cqrs.service.client;

import uz.booker.cqrs.domain.model.Client;
import uz.booker.cqrs.service.CommandService;
import uz.booker.cqrs.service.QueryService;

public interface ClientService
        extends QueryService<Client>, CommandService<Client> {

    Client getByUsername(String username);

    boolean existsByUsername(String username);


}
