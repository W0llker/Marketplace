package ru.petproect.marketplace.dto.mapper;

import org.mapstruct.Mapper;
import ru.petproect.marketplace.dto.order.OrderRequest;
import ru.petproect.marketplace.dto.order.OrderResponse;
import ru.petproect.marketplace.entiry.Order;

@Mapper(componentModel = "spring")
public interface OrderMapper extends BasicMapper<Order, OrderRequest, OrderResponse> {
}
