package ru.petproect.marketplace.dto.mapper;

import org.mapstruct.Mapper;
import ru.petproect.marketplace.dto.application.ApplicationRequest;
import ru.petproect.marketplace.dto.application.ApplicationResponse;
import ru.petproect.marketplace.entiry.Application;

@Mapper(componentModel = "spriong")
public interface ApplicationMapper extends BasicMapper<Application, ApplicationRequest, ApplicationResponse> {
}
