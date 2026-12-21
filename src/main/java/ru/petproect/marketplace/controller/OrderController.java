package ru.petproect.marketplace.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.petproect.marketplace.dto.application.ApplicationResponse;
import ru.petproect.marketplace.dto.order.OrderRequest;
import ru.petproect.marketplace.dto.order.OrderResponse;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {
    //todo create Order, Delete Order, FindOrder, getAllOrder

    @GetMapping("/myOrder")
    public ResponseEntity<List<OrderResponse>> getMyOrder() {
        return ResponseEntity.ok(null);
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest orderRequest) {
        return ResponseEntity.ok(null);
    }
    //онли бустер или менеджеры
    @GetMapping("/availableOrder")
    public ResponseEntity<List<OrderResponse>> getAvailableOrder() {
        return ResponseEntity.ok(null);
    }
}
