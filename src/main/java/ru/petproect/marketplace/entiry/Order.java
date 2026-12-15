package ru.petproect.marketplace.entiry;

import jakarta.persistence.*;
import ru.petproect.marketplace.entiry.service.Service;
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

    @Column(name = "create_order", nullable = false)
    private LocalDateTime createOrder;

    @Enumerated(EnumType.STRING)
    @Column(length = 30, nullable = false)
    private StatusOrder status;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "booster_id")
    private Booster booster;

    @ManyToOne
    @JoinColumn(name = "manager_id")
    private Manager manager;

    @ManyToOne
    @JoinColumn(name = "service_id", nullable = false)
    private Service services;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "order")
    private Feedback feedback;

    @Column(nullable = false, precision = 6, scale = 2)
    private BigDecimal price;
}
