package ru.petproect.marketplace.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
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
@Transactional
public class UserService implements UserServiceApi {
    private final UserMapper userMapper;
    private final AccountRepository accountRepository;

    @Autowired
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

    @Override
    public void delete(Long id) {

    }

    @Override
    public UserResponse update(UserRequest request) {
        return null;
    }

    @Override
    public UserResponse findById(Long id) {
        return null;
    }

    public void updateVerificationToken(Integer id, String verificationToken) {
        accountRepository.updateVerificationToken(id, verificationToken);
    }

    public void updateAccountVerified(Integer id) {
        accountRepository.updateAccountVerified(id);
    }

    public Account findByEmail(String email) {
        return accountRepository.findByEmail(email);
    }
}
