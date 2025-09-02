package com.example.shop;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import com.example.shop.orders.OrderPlaced;
import com.example.shop.orders.OrderService;
import com.example.shop.payments.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;

@SpringBootTest
class ModulithTest {

  @Autowired
  private OrderService orderService;

  @MockitoSpyBean
  PaymentService paymentService;

  @Test
  void verifyModularity() {
    ApplicationModules modules = ApplicationModules.of(ShopApplication.class);
    modules.verify(); // Will fail if there are invalid dependencies
  }

  @Test
  void whenOrderPlacedShouldProcessPayment() {
    orderService.placeOrder("123");
    verify(paymentService, times(1)).handleOrderPlaced(new OrderPlaced("123"));
  }
}
