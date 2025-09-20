package uz.booker.cqrs.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uz.booker.cqrs.domain.model.Client;
import uz.booker.cqrs.service.client.ClientService;
import uz.booker.cqrs.web.dto.AccountDto;
import uz.booker.cqrs.web.dto.CardDto;
import uz.booker.cqrs.web.dto.ClientDto;
import uz.booker.cqrs.web.dto.mapper.AccountMapper;
import uz.booker.cqrs.web.dto.mapper.CardMapper;
import uz.booker.cqrs.web.dto.mapper.ClientMapper;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    private final ClientMapper clientMapper;

    private final CardMapper cardMapper;

    private final AccountMapper accountMapper;


    @GetMapping("/{id}")
    @PreAuthorize("@ssi.canAccessClient(#id)")
    public ClientDto getById(
            @PathVariable final UUID id
            ){
        Client client = clientService.getById(id);
        return clientMapper.toDto(client);
    }

    @GetMapping("/{id}/cards")
    @PreAuthorize("@ssi.canAccessClient(#id)")
    public List<CardDto> getCardsById(
            @PathVariable final UUID id
    ) {
        Client client = clientService.getById(id);
        return cardMapper.toDtoList(client.getCards());
    }

    @GetMapping("{id}/account")
    @PreAuthorize("@ssi.canAccessClient(#id)")
    public AccountDto getAccountById(
            @PathVariable final UUID id
    ){
        Client client = clientService.getById(id);
        return accountMapper.toDto(client.getAccount());
    }




}
