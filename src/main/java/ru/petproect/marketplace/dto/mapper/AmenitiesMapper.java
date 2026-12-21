package ru.petproect.marketplace.dto.mapper;

import org.mapstruct.Mapper;
import ru.petproect.marketplace.dto.amenities.AmenitiesRequest;
import ru.petproect.marketplace.dto.amenities.AmenitiesResponse;
import ru.petproect.marketplace.entiry.service.Amenities;

@Mapper(componentModel = "spring")
public interface AmenitiesMapper extends BasicMapper<Amenities, AmenitiesRequest, AmenitiesResponse> {
}
