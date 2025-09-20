package uz.booker.cqrs.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.booker.cqrs.domain.model.Card;
import uz.booker.cqrs.service.card.CardService;
import uz.booker.cqrs.web.dto.CardDto;
import uz.booker.cqrs.web.dto.TransactionDto;
import uz.booker.cqrs.web.dto.mapper.CardMapper;
import uz.booker.cqrs.web.dto.mapper.TransactionMapper;
import uz.booker.cqrs.web.security.SecurityUser;
import uz.booker.cqrs.web.security.service.SecurityService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    private final CardMapper cardMapper;

    private final TransactionMapper transactionMapper;

    private final SecurityService securityService;

    @PostMapping
    public void create(){
        SecurityUser user = securityService.getUserFromRequest();
        cardService.createByClientId(user.getId());
    }

    @GetMapping("/{id}")
    @PreAuthorize("@ssi.canAccessCard(#id)")
    public CardDto getById(
            @PathVariable final UUID id
    ){
        Card card = cardService.getById(id);
        return cardMapper.toDto(card);
    }

    @GetMapping("/{id}/transactions")
    @PreAuthorize("@ssi.canAccessCard(#id)")
    public List<TransactionDto> getTransactionsById(
            @PathVariable final UUID id
    ){
        Card card = cardService.getById(id);
        return  transactionMapper.toDtoList(card.getTransactions());
    }

}
