package uz.booker.cqrs.service.card;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.booker.cqrs.domain.exception.ResourceNotFoundException;
import uz.booker.cqrs.domain.model.Account;
import uz.booker.cqrs.domain.model.Card;
import uz.booker.cqrs.repository.AccountRepository;
import uz.booker.cqrs.repository.CardRepository;
import uz.booker.cqrs.service.account.AccountQueryService;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CardQueryServiceI implements CardQueryService {

    private final CardRepository repository;

    @Override
    public Card getById(UUID id) {
        return repository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);
    }

    @Override
    public boolean existsByNumberAndDate(String number, String date) {
        return repository.existsByNumberAndDate(number,date);
    }

    @Override
    public Card getByNumberAndDateAndCvv(String number, String date, String cvv) {
        return repository.findByNumberAndDateAndCvv(number,date,cvv)
                .orElseThrow(ResourceNotFoundException::new);
    }
}
