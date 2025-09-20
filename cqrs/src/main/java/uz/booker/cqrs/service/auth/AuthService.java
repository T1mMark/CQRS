package uz.booker.cqrs.service.auth;

import uz.booker.cqrs.domain.model.Client;
import uz.booker.cqrs.web.dto.LoginRequestDto;
import uz.booker.cqrs.web.dto.LoginResponseDto;

public interface AuthService {

    void register(Client client);

    LoginResponseDto login(LoginRequestDto request);

}
