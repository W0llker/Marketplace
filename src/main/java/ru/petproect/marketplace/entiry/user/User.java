package ru.petproect.marketplace.entiry.user;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import ru.petproect.marketplace.entiry.Feedback;
import ru.petproect.marketplace.entiry.Order;

import java.util.List;

@Entity
@DiscriminatorValue("USER")
public class User extends Account {
    @OneToMany(mappedBy = "user")
    private List<Order> orders;

    @OneToMany(mappedBy = "user")
    private List<Feedback> feedbacks;
}
