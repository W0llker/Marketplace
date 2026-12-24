package ru.petproect.marketplace.dto.order;

import ru.petproect.marketplace.dto.amenities.AmenitiesRequest;
import ru.petproect.marketplace.dto.user.registration.AccountRequest;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderRequest(AccountRequest request, LocalDateTime createOrder,
                           AmenitiesRequest amenities, BigDecimal price) {
}
