package ru.petproect.marketplace.entiry.user;

import jakarta.persistence.*;
import ru.petproect.marketplace.entiry.Order;

import java.util.List;

@Entity
@Table(name = "managers")
public class Manager extends Account {
    @Enumerated(EnumType.STRING)
    private StatusAccount status;

    @OneToMany(mappedBy = "manager")
    List<Order> orders;
}
