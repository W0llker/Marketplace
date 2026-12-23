package ru.petproect.marketplace.dto.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountRequest {

    private Integer id;

    private String login;

    private String email;

    private String password;

    private String region;

    private String verificationToken;

}
