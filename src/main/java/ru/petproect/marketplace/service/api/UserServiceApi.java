package ru.petproect.marketplace.service.api;

import ru.petproect.marketplace.dto.user.registration.AccountRequest;
import ru.petproect.marketplace.dto.user.registration.AccountResponse;

public interface UserServiceApi extends CrudApi<AccountRequest, AccountResponse> {
}
