package ru.petproect.marketplace.entiry.user;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "accounts")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 85, unique = true)
    private String login;

    @Column(nullable = false, length = 255, unique = true)
    private String email;

    @Column(nullable = false, length = 100)
    private String password;

    @Column(length = 30)
    private String region;

    @Column(name = "status_account", nullable = false, length = 30)
    @Enumerated(EnumType.STRING)
    private StatusAccount status;

    @Column(name = "account_role", nullable = false, length = 30)
    @Enumerated(EnumType.STRING)
    private AccountRole role;

    private boolean isVerified;

    @Column(nullable = false, length = 255)
    private String verificationToken;

    @Column(name = "reset_token", length = 255)
    private String resetToken;

}
