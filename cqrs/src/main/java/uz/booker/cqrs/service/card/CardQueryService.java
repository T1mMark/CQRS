package uz.booker.cqrs.service.card;

import uz.booker.cqrs.domain.model.Card;
import uz.booker.cqrs.service.QueryService;

public interface CardQueryService extends QueryService<Card> {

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
