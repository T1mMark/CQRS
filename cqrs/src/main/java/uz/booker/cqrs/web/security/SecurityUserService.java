package uz.booker.cqrs.web.security;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import uz.booker.cqrs.domain.model.Client;
import uz.booker.cqrs.service.client.ClientService;

@Service
@RequiredArgsConstructor
public class SecurityUserService implements UserDetailsService {

    private final ClientService clientService;

    @Override
    @SneakyThrows
    public UserDetails loadUserByUsername(String username){
        Client client = clientService.getByUsername(username);
        return new SecurityUser(client);
    }


}
