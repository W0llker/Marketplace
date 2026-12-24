package ru.petproect.marketplace.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import ru.petproect.marketplace.dto.mapper.UserMapper;
import ru.petproect.marketplace.dto.user.registration.AccountRequest;
import ru.petproect.marketplace.dto.user.registration.AccountResponse;
import ru.petproect.marketplace.entiry.user.Account;
import ru.petproect.marketplace.entiry.user.AccountRole;
import ru.petproect.marketplace.entiry.user.StatusAccount;
import ru.petproect.marketplace.repository.AccountRepository;
import ru.petproect.marketplace.service.api.UserServiceApi;

import java.util.Objects;

@Service
@Transactional
public class AccountService implements UserServiceApi {
    private final UserMapper userMapper;
    private final AccountRepository accountRepository;

    @Autowired
    public AccountService(UserMapper userMapper, AccountRepository repository) {
        this.userMapper = userMapper;
        this.accountRepository = repository;
    }

    @Override
    public AccountResponse save(AccountRequest userRequest) {
        var currentNewUser = userMapper.toEntity(userRequest);
        currentNewUser.setRole(AccountRole.USER);
        currentNewUser.setStatus(StatusAccount.ACTIVE);
        accountRepository.save(currentNewUser);
        return userMapper.toDto(currentNewUser);
    }

    @Override
    public AccountResponse update(AccountRequest request) {
        return null;
    }

    @Override
    public AccountResponse findById(Long id) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }

    public void updateVerificationToken(Integer id, String verificationToken) {
        accountRepository.updateVerificationToken(id, verificationToken);
    }

    public void updateAccountVerified(Integer id) {
        accountRepository.updateAccountVerified(id);
    }

    public Account findByEmail(String email) {
        return accountRepository.findAccountByEmailIgnoreCase(email).orElse(null);
    }

    public Account getCurrentAccount() {
        String email = Objects.requireNonNull(SecurityContextHolder.getContext()
                .getAuthentication()).getName();

        return accountRepository.findAccountByEmailIgnoreCase(email)
                .orElseThrow(() -> new IllegalArgumentException("No account found with email: " + email));

    }
}
