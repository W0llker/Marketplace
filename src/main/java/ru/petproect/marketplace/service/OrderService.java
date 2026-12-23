package ru.petproect.marketplace.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.petproect.marketplace.dto.mapper.OrderMapper;
import ru.petproect.marketplace.dto.order.OrderResponse;
import ru.petproect.marketplace.entiry.Order;
import ru.petproect.marketplace.entiry.StatusOrder;
import ru.petproect.marketplace.entiry.user.Account;
import ru.petproect.marketplace.entiry.user.AccountRole;
import ru.petproect.marketplace.repository.OrdersRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrdersRepository ordersRepository;

    @Autowired
    private OrderMapper orderMapper;

    public List<OrderResponse> findAllOrdersByAccountId(Integer accountId) {
        return ordersRepository.findAllByUserId(accountId).stream()
                .map(orderMapper::toDto)
                .toList();
    }

    public List<OrderResponse> findAllOrdersByStatus(StatusOrder status) {
        return ordersRepository.findAllByStatus(status).stream()
                .map(orderMapper::toDto)
                .toList();
    }
}
