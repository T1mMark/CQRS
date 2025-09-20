package uz.booker.cqrs.service.auth;

import io.github.ilyalisov.jwt.config.TokenParameters;
import io.github.ilyalisov.jwt.service.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uz.booker.cqrs.domain.exception.ResourceAlreadyExistsException;
import uz.booker.cqrs.domain.model.Client;
import uz.booker.cqrs.service.client.ClientService;
import uz.booker.cqrs.web.dto.LoginRequestDto;
import uz.booker.cqrs.web.dto.LoginResponseDto;
import uz.booker.cqrs.web.security.jwt.JwtProperties;
import uz.booker.cqrs.web.security.jwt.TokenType;

@Service
@RequiredArgsConstructor
public class AuthServiceI implements AuthService{

    private final TokenService tokenService;
    private final ClientService clientService;
    private final JwtProperties jwtProperties;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void register(Client client) {
        if (clientService.existsByUsername(client.getUsername())){
            throw new ResourceAlreadyExistsException();
        }
        client.setPassword(passwordEncoder.encode(client.getPassword()));
        clientService.create(client);
    }

    @Override
    public LoginResponseDto login(LoginRequestDto request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword())
        );
        LoginResponseDto response = new LoginResponseDto();
        response.setAccess(
                tokenService.create(
                        TokenParameters.builder(
                                request.getUsername(),
                                TokenType.ACCESS.name(),
                                jwtProperties.getAccess()
                        ).build()
                )
        );
        response.setRefresh(
                tokenService.create(
                        TokenParameters.builder(
                                request.getUsername(),
                                TokenType.REFRESH.name(),
                                jwtProperties.getRefresh()
                        ).build()
                )
        );
        return response;
    }
}
