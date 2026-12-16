package ru.petproect.marketplace.service;

import org.springframework.stereotype.Service;
import ru.petproect.marketplace.dto.mapper.UserMapper;
import ru.petproect.marketplace.dto.user.UserRequest;
import ru.petproect.marketplace.dto.user.UserResponse;
import ru.petproect.marketplace.entiry.user.Account;
import ru.petproect.marketplace.entiry.user.AccountRole;
import ru.petproect.marketplace.entiry.user.StatusAccount;
import ru.petproect.marketplace.repository.AccountRepository;
import ru.petproect.marketplace.service.api.UserServiceApi;

@Service
public class UserService implements UserServiceApi {
    private final UserMapper userMapper;
    private final AccountRepository accountRepository;

    public UserService(UserMapper userMapper, AccountRepository repository) {
        this.userMapper = userMapper;
        this.accountRepository = repository;
    }

    @Override
    public UserResponse save(UserRequest userRequest) {
        var currentNewUser = userMapper.toEntity(userRequest);
        currentNewUser.setRole(AccountRole.USER);
        currentNewUser.setStatus(StatusAccount.ACTIVE);
        accountRepository.save(currentNewUser);
        return userMapper.toDto(currentNewUser);
    }

    public UserResponse update(UserRequest userRequest) {
        var updateUser = accountRepository.save(userMapper.toEntity(userRequest));
        return userMapper.toDto(updateUser);
    }

    public Account findByEmail(String email) {
        return accountRepository.findByEmail(email);
    }

    @Override
    public void delete(Long id) {

    }

    @Override
    public UserResponse findById(Long id) {
        return null;
    }
}
