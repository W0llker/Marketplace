package ru.petproect.marketplace.dto.user.registration;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.petproect.marketplace.entiry.user.AccountRole;
import ru.petproect.marketplace.entiry.user.StatusAccount;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountResponse {

    private Integer id;

    private String login;

    private String email;

    private String region;

    private StatusAccount status;

    private AccountRole role;
}
