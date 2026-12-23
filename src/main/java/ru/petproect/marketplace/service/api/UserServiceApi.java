package ru.petproect.marketplace.service.api;

import ru.petproect.marketplace.dto.user.AccountRequest;
import ru.petproect.marketplace.dto.user.AccountResponse;

public interface UserServiceApi extends CrudApi<AccountRequest, AccountResponse> {
}
