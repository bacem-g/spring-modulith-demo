package com.example.shop.payments;

import com.example.shop.orders.OrderPlaced;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @EventListener
    public void handleOrderPlaced(OrderPlaced event) {
        System.out.println("Processing payment for order: " + event.orderId());
    }
}
