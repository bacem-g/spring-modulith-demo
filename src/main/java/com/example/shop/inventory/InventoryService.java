package com.example.shop.inventory;

import org.springframework.stereotype.Service;

@Service
public class InventoryService {
    public void reserveItem(String itemId) {
        System.out.println("Reserving item: " + itemId);
    }
}
