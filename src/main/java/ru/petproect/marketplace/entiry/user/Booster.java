package ru.petproect.marketplace.entiry.user;

import ru.petproect.marketplace.entiry.Orders;
import ru.petproect.marketplace.entiry.service.Services;

import java.util.List;

public class Booster extends Account {
    private String name;
    private String surname;
    private StatusAccount status;
    private List<Services> services;
    private List<Orders> orders;
}
