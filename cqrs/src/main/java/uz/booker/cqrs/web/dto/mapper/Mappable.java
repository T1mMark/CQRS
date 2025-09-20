package uz.booker.cqrs.web.dto.mapper;

import java.util.List;

public interface Mappable <E, D>{

    E fromDto(D dto);

    D toDto(E entity);

    List<D> toDtoList(List<E> entities);

}
