package ru.petproect.marketplace.dto.mapper;

import org.mapstruct.Mapper;

public interface BasicMapper<E, REQ, RESP> {
    E toEntity(REQ req);

    RESP toDto(E entity);
}
