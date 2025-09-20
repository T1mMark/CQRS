package uz.booker.cqrs.events;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.booker.cqrs.domain.aggregate.Aggregate;
import uz.booker.cqrs.domain.model.Client;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class ClientCreateEvent extends AbstractEvent {

    public ClientCreateEvent(Client payload) {
        super(null,EventType.CLIENT_CREATE, payload);
    }

    @Override
    public void apply(Aggregate aggregate) {
        
    }
}
