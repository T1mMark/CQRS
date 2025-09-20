package uz.booker.cqrs.web.security.service;

import uz.booker.cqrs.domain.model.Card;
import uz.booker.cqrs.web.security.SecurityUser;

import java.util.UUID;

public interface SecurityService {

    SecurityUser getUserFromRequest();

    boolean canAccessClient(UUID clientId);

    boolean canAccessCard(UUID cardId);

    boolean canAccessCard(Card card);

    boolean canAccessTransaction(UUID transactionId);


}
