package uz.booker.cqrs.service.client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.booker.cqrs.domain.exception.ResourceNotFoundException;
import uz.booker.cqrs.domain.model.Client;
import uz.booker.cqrs.repository.ClientRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClientQueryServiceI implements ClientQueryService {

    private final ClientRepository repository;

    @Override
    public Client getById(UUID id) {
        return repository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);
    }

    @Override
    public Client getByUsername(String username) {
        return repository.findByUsername(username)
                .orElseThrow(ResourceNotFoundException::new);
    }

    @Override
    public boolean existsByUsername(String username) {
        return repository.existsByUsername(username);
    }
}
