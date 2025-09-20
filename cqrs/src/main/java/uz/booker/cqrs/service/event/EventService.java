package uz.booker.cqrs.service.event;

import uz.booker.cqrs.events.AbstractEvent;

public interface EventService {

    void create(AbstractEvent event);

}
