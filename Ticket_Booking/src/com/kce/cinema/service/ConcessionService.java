package com.kce.cinema.service;

import com.kce.cinema.model.Booking;
import com.kce.cinema.model.ConcessionOrder;

import java.util.*;

public class ConcessionService {
    private static int orderCounter = 5000;
    private List<ConcessionOrder> orders = new ArrayList<>();

    public ConcessionOrder placeOrder(Map<String, Integer> items, Booking booking) {
        ConcessionOrder order = new ConcessionOrder(++orderCounter, items, booking);
        orders.add(order);
        return order;
    }

    public ConcessionOrder placeStandaloneOrder(Map<String, Integer> items) {
        return placeOrder(items, null);
    }

    public List<ConcessionOrder> getAllOrders() {
        return orders;
    }

    public double calculateTotal(Map<String, Integer> items) {
        Map<String, Double> priceList = Map.of(
            "Popcorn", 120.0,
            "Soda", 80.0,
            "Nachos", 150.0,
            "Candy", 60.0
        );

        double total = 0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            double price = priceList.getOrDefault(entry.getKey(), 0.0);
            total += price * entry.getValue();
        }
        return total;
    }
}
