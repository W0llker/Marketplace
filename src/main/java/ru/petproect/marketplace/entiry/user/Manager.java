package ru.petproect.marketplace.entiry.user;

import jakarta.persistence.*;
import ru.petproect.marketplace.entiry.Order;

import java.util.List;

@Entity
@DiscriminatorValue("MANAGER")
public class Manager extends Account {
    @OneToMany(mappedBy = "manager")
    List<Order> orders;
}
