package ru.petproect.marketplace.entiry;

import jakarta.persistence.*;
import ru.petproect.marketplace.entiry.service.Services;
import ru.petproect.marketplace.entiry.user.Booster;
import ru.petproect.marketplace.entiry.user.Manager;
import ru.petproect.marketplace.entiry.user.User;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    private LocalDateTime createOrder;

    @Enumerated(EnumType.STRING)
    private StatusOrder status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "booster_id")
    private Booster booster;

    @ManyToOne
    @JoinColumn(name = "manager_id")
    private Manager manager;

    @ManyToOne
    @JoinColumn(name = "service_id")
    private Services services;

    @ManyToOne
    @JoinColumn(name = "feedback_id")
    private Feedback feedback;


    private BigDecimal price;
}
