package ru.petproect.marketplace.entiry;

import jakarta.persistence.*;
import ru.petproect.marketplace.entiry.service.Services;
import ru.petproect.marketplace.entiry.user.Booster;
import ru.petproect.marketplace.entiry.user.Manager;
import ru.petproect.marketplace.entiry.user.User;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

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
    private User user;
    @ManyToOne
    private Booster booster;
    @ManyToOne
    private Manager manager;
    @OneToMany
    private List<Services> services;
    private BigDecimal price;
}
