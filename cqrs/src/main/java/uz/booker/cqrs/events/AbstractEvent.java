package uz.booker.cqrs.events;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import uz.booker.cqrs.domain.model.ObjectConverter;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.hibernate.type.SqlTypes.JSON;
import static org.hibernate.type.SqlTypes.VARCHAR;

@Table(name = "events")
@Entity
@Getter
@Setter
@NoArgsConstructor
public abstract class AbstractEvent implements Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JdbcTypeCode(VARCHAR)
    private UUID aggregateId;

    @Enumerated(EnumType.STRING)
    private EventType type;

    @CreationTimestamp
    private LocalDateTime timestamp;

    @JdbcTypeCode(JSON)
    @Convert(converter = ObjectConverter.class)
    private Object payload;

    public AbstractEvent(UUID aggregateId, EventType type, Object payload) {
        this.aggregateId = aggregateId;
        this.payload = payload;
        this.type = type;
    }
}
