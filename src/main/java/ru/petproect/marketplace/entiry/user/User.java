package ru.petproect.marketplace.entiry.user;

import com.fasterxml.jackson.annotation.JsonFormat;
import ru.petproect.marketplace.entiry.Feedback;
import ru.petproect.marketplace.entiry.Orders;

import java.util.List;

public class User extends Account {
    private List<Orders> orders;
    private List<Feedback> feedbacks;
}
