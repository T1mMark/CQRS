package uz.booker.cqrs.web.dto.mapper;

import org.mapstruct.Mapper;
import uz.booker.cqrs.domain.model.Account;
import uz.booker.cqrs.web.dto.AccountDto;

@Mapper(componentModel = "spring")
public interface AccountMapper extends Mappable<Account, AccountDto> {
}
