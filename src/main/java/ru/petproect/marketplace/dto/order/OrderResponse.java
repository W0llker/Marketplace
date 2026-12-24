package ru.petproect.marketplace.dto.order;

import ru.petproect.marketplace.dto.amenities.AmenitiesResponse;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderResponse(Integer id, LocalDateTime createOrder,
                            AmenitiesResponse amenities, BigDecimal price) {
}
