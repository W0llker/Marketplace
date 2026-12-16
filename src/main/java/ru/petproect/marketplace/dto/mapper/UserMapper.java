package ru.petproect.marketplace.dto.mapper;

import org.mapstruct.Mapper;
import ru.petproect.marketplace.dto.user.UserRequest;
import ru.petproect.marketplace.dto.user.UserResponse;
import ru.petproect.marketplace.entiry.user.Account;

@Mapper(componentModel = "spring")
public interface UserMapper extends BasicMapper<Account, UserRequest, UserResponse> {
}
