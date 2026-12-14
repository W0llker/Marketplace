package ru.petproect.marketplace.entiry.user;

import jakarta.persistence.*;
import ru.petproect.marketplace.entiry.Order;
import ru.petproect.marketplace.entiry.service.GameCategory;
import ru.petproect.marketplace.entiry.service.Services;

import java.util.List;
import java.util.Set;

@Entity
@Table(name = "boosters")
public class Booster extends Account {
    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 150)
    private String surname;

    @Enumerated(EnumType.STRING)
    private StatusAccount status;

    @Enumerated(EnumType.STRING)
    private Set<GameCategory> gameCategorySet;

    @OneToMany
    private List<Order> orders;
}
