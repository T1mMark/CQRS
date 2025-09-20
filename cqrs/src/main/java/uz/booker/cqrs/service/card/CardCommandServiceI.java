package uz.booker.cqrs.service.card;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.booker.cqrs.domain.model.Card;
import uz.booker.cqrs.events.CardCreateEvent;
import uz.booker.cqrs.service.event.EventService;

@Service
@RequiredArgsConstructor
@Transactional
public class CardCommandServiceI implements CardCommandService {

    private final EventService eventService;

    @Override
    public void create(Card object) {
        CardCreateEvent event = new CardCreateEvent(object);
        this.eventService.create(event);
    }
}
