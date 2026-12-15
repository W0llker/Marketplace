package ru.petproect.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.petproect.marketplace.entiry.Order;

public interface OrdersRepository extends JpaRepository<Order, Integer> {
}
