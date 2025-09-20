package uz.booker.cqrs.web.dto.mapper;

import org.mapstruct.Mapper;
import uz.booker.cqrs.domain.model.Card;
import uz.booker.cqrs.web.dto.CardDto;

@Mapper(componentModel = "spring")
public interface CardMapper extends Mappable<Card, CardDto> {
}
