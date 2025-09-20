package uz.booker.cqrs.web.dto.mapper;

import org.mapstruct.Mapper;
import uz.booker.cqrs.domain.model.Client;
import uz.booker.cqrs.web.dto.ClientDto;

@Mapper(componentModel = "spring")
public interface ClientMapper extends Mappable<Client, ClientDto>{
}
