package uz.booker.cqrs.service.transaction;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.booker.cqrs.domain.model.Transaction;
import uz.booker.cqrs.events.TransactionCreateEvent;
import uz.booker.cqrs.service.event.EventService;

@Service
@RequiredArgsConstructor
@Transactional
public class TransactionCommandServiceI implements TransactionCommandService {

    private final EventService eventService;

    @Override
    public void create(Transaction object) {
        TransactionCreateEvent event = new TransactionCreateEvent(object);
        this.eventService.create(event);
    }
}
