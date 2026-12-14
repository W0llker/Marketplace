package ru.petproect.marketplace.entiry.user;

import jakarta.persistence.*;
import ru.petproect.marketplace.entiry.Order;


import java.util.List;
import java.util.Set;

@Entity
@Table(name = "boosters")
public class Booster extends Account {
    @Column(nullable = false, length = 150)
    private String name;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "booster")
    private Set<BoosterAccess> accessSet;

    @Column(nullable = false, length = 150)
    private String surname;

    @OneToMany(mappedBy = "booster")
    private List<Order> orders;
}
