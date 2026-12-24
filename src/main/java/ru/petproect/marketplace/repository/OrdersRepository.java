package ru.petproect.marketplace.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.petproect.marketplace.entiry.Order;
import ru.petproect.marketplace.entiry.StatusOrder;

import java.util.List;

public interface OrdersRepository extends JpaRepository<Order, Integer> {
    List<Order> findAllByUserId(Integer userId);

    List<Order> findAllByManagerId(Integer managerId);

    List<Order> findAllByBoosterId(Integer BoosterId);

    @EntityGraph(attributePaths = {
            "amenities",
            "amenities.categories",
            "amenities.categories.game"
    })
    List<Order> findAllByStatus(StatusOrder status);
}
