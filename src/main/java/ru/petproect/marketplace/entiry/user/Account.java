package ru.petproect.marketplace.entiry.user;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "account_role", discriminatorType = DiscriminatorType.STRING, length = 30)
@Table(name = "accounts")
public abstract class Account {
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
}
