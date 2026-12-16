package ru.petproect.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.petproect.marketplace.entiry.user.Account;

public interface AccountRepository extends JpaRepository<Account, Integer> {
    Account findByEmail(String email);
}
