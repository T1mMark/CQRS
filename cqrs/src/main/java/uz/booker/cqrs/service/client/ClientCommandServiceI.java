package uz.booker.cqrs.service.client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.booker.cqrs.domain.model.Client;
import uz.booker.cqrs.events.ClientCreateEvent;
import uz.booker.cqrs.service.event.EventService;

@Service
@RequiredArgsConstructor
@Transactional
public class ClientCommandServiceI implements ClientCommandService {

    private final EventService eventService;

    @Override
    public void create(Client object) {
        ClientCreateEvent event = new ClientCreateEvent(object);
        this.eventService.create(event);
    }
}
