package ru.petproect.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import ru.petproect.marketplace.entiry.user.Account;

public interface AccountRepository extends JpaRepository<Account, Integer> {
    Account findByEmail(String email);

    @Modifying
    @Query("UPDATE Account SET verificationToken = :verificationToken WHERE id = :id")
    void updateVerificationToken(Integer id, String verificationToken);

    @Modifying
    @Query("UPDATE Account SET isVerified = true, verificationToken = null WHERE id = :id")
    void updateAccountVerified(Integer id);
}
