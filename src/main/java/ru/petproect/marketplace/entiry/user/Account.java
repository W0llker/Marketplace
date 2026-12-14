package ru.petproect.marketplace.entiry.user;

import jakarta.persistence.*;

import java.util.Set;

@MappedSuperclass
public abstract class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 85, unique = true)
    private String login;

    @Column(nullable = false, length = 85, unique = true)
    private String email;

    @Column(nullable = false, length = 85)
    private String password;

    @Column
    private String region;

    @Enumerated(EnumType.STRING)
    private AccountRole role;
}
