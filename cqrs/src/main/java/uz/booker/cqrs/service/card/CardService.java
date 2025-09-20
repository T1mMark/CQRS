package uz.booker.cqrs.service.card;

import uz.booker.cqrs.domain.model.Card;
import uz.booker.cqrs.service.CommandService;
import uz.booker.cqrs.service.QueryService;


import java.util.UUID;

public interface CardService
        extends QueryService<Card>, CommandService<Card> {

    void createByClientId(UUID clientId);

    boolean existsByNumberAndDate(
            String number,
            String date
    );

    Card getByNumberAndDateAndCvv(
            String number,
            String date,
            String cvv
    );

}
