package ru.petproect.marketplace.dto.mapper;

import org.mapstruct.Mapper;
import ru.petproect.marketplace.dto.user.registration.AccountRequest;
import ru.petproect.marketplace.dto.user.registration.AccountResponse;
import ru.petproect.marketplace.entiry.user.Account;

@Mapper(componentModel = "spring")
public interface UserMapper extends BasicMapper<Account, AccountRequest, AccountResponse> {
}
