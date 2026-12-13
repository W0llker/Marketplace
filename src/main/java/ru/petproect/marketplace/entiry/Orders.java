package ru.petproect.marketplace.entiry;

import ru.petproect.marketplace.entiry.service.Services;
import ru.petproect.marketplace.entiry.user.Booster;
import ru.petproect.marketplace.entiry.user.Manager;
import ru.petproect.marketplace.entiry.user.User;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Orders {
    private Integer id;
    private LocalDateTime createOrder;
    private StatusOrder status;
    private User user;
    private Booster booster;
    private Manager manager;
    private List<Services> services;
    private BigDecimal price;
}
