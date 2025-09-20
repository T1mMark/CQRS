package uz.booker.cqrs.service.card;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.booker.cqrs.domain.model.Card;
import uz.booker.cqrs.domain.model.Client;
import uz.booker.cqrs.service.client.ClientService;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CardServiceI implements CardService{

    private final CardQueryService queryService;

    private final CardCommandService commandService;

    private final ClientService clientService;

    @Override
    public void create(Card object) {
        this.commandService.create(object);
    }

    @Override
    public void createByClientId(UUID clientId) {
        Client client = clientService.getById(clientId);
        Card card = new Card(client.getAccount());
        commandService.create(card);
    }

    @Override
    public Card getById(UUID id) {
        return this.queryService.getById(id);
    }

    @Override
    public boolean existsByNumberAndDate(String number, String date) {
        return queryService.existsByNumberAndDate(number, date);
    }

    @Override
    public Card getByNumberAndDateAndCvv(String number, String date, String cvv) {
        return queryService.getByNumberAndDateAndCvv(
                number,
                date,
                cvv
        );
    }


}
