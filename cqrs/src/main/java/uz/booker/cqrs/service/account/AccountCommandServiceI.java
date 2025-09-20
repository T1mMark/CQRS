package uz.booker.cqrs.service.account;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.booker.cqrs.domain.model.Account;
import uz.booker.cqrs.events.AccountCreateEvent;
import uz.booker.cqrs.service.event.EventService;

@Service
@RequiredArgsConstructor
@Transactional
public class AccountCommandServiceI implements AccountCommandService {

    private final EventService eventService;

    @Override
    public void create(Account object) {
        AccountCreateEvent event = new AccountCreateEvent(object);
        this.eventService.create(event);
    }
}
