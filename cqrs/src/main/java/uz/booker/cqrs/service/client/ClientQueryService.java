package uz.booker.cqrs.service.client;

import uz.booker.cqrs.domain.model.Client;
import uz.booker.cqrs.service.QueryService;

public interface ClientQueryService extends QueryService<Client> {

    Client getByUsername(String username);

    boolean existsByUsername(String username);

}
