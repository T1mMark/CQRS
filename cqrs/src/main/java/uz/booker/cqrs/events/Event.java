package uz.booker.cqrs.events;

import uz.booker.cqrs.domain.aggregate.Aggregate;

public interface Event {

    void apply(Aggregate aggregate);
}
