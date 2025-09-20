package uz.booker.cqrs.service.event;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.booker.cqrs.events.AbstractEvent;
import uz.booker.cqrs.repository.EventRepository;

@Service
@RequiredArgsConstructor
public class EventServiceI implements EventService {

    private final EventRepository repository;

    @Override
    public void create(AbstractEvent event) {
        repository.save(event);
    }

}
