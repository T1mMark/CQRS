package uz.booker.cqrs.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uz.booker.cqrs.domain.model.Client;
import uz.booker.cqrs.service.auth.AuthService;
import uz.booker.cqrs.web.dto.ClientDto;
import uz.booker.cqrs.web.dto.LoginRequestDto;
import uz.booker.cqrs.web.dto.LoginResponseDto;
import uz.booker.cqrs.web.dto.OnCreate;
import uz.booker.cqrs.web.dto.mapper.ClientMapper;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    private final ClientMapper clientMapper;


    @PostMapping("/register")
    public void register(
            @RequestBody @Validated(OnCreate.class) final ClientDto clientDto
    ){
        Client client = clientMapper.fromDto(clientDto);
        authService.register(client);
    }

    @PostMapping("/login")
    public LoginResponseDto login(
            @RequestBody @Validated final LoginRequestDto dto
    ){
        return authService.login(dto);
    }

}
