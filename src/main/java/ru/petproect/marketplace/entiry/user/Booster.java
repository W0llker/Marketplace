package ru.petproect.marketplace.entiry.user;

import jakarta.persistence.*;
import ru.petproect.marketplace.entiry.Order;


import java.util.List;
import java.util.Set;

@Entity
@DiscriminatorValue("BOOSTER")
public class Booster extends Account {

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "booster")
    private Set<BoosterAccess> accessSet;


    @OneToMany(mappedBy = "booster")
    private List<Order> orders;
}
