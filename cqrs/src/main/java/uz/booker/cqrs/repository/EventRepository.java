package uz.booker.cqrs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uz.booker.cqrs.events.AbstractEvent;


@Repository
public interface EventRepository extends JpaRepository<AbstractEvent, Long> {
}
