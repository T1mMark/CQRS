package uz.booker.cqrs.service.client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.booker.cqrs.domain.model.Card;
import uz.booker.cqrs.domain.model.Client;
import uz.booker.cqrs.service.card.CardCommandService;
import uz.booker.cqrs.service.card.CardQueryService;
import uz.booker.cqrs.service.card.CardService;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClientServiceI implements ClientService {

    private final ClientQueryService queryService;

    private final ClientCommandService commandService;

    @Override
    public void create(Client object) {
        this.commandService.create(object);
    }

    @Override
    public Client getById(UUID id) {
        return this.queryService.getById(id);
    }


    @Override
    public Client getByUsername(String username) {
        return queryService.getByUsername(username);
    }

    @Override
    public boolean existsByUsername(String username) {
        return queryService.existsByUsername(username);
    }
}
