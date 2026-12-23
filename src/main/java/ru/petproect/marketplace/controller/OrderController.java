package ru.petproect.marketplace.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.petproect.marketplace.dto.order.OrderRequest;
import ru.petproect.marketplace.dto.order.OrderResponse;
import ru.petproect.marketplace.entiry.StatusOrder;
import ru.petproect.marketplace.entiry.user.Account;
import ru.petproect.marketplace.service.AccountService;
import ru.petproect.marketplace.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {
    //todo create Order, Delete Order, FindOrder, getAllOrder
    @Autowired
    private AccountService accountService;

    @Autowired
    private OrderService orderService;

    @GetMapping("/myOrder")
    public ResponseEntity<List<OrderResponse>> getMyOrder() {
        var currentAccount = accountService.getCurrentAccount();
        return ResponseEntity.ok(orderService.findAllOrdersByAccountId(currentAccount.getId()));
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest orderRequest) {
        return ResponseEntity.ok(null);
    }

    //онли бустер или менеджеры
    @GetMapping("/availableOrder")
    public ResponseEntity<List<OrderResponse>> getAvailableOrder() {
        return ResponseEntity.ok(orderService.findAllOrdersByStatus(StatusOrder.CREATED_NEW));
    }
}
