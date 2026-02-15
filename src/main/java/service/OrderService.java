package service;

import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class OrderService {

    public String placeOrder(String product, int quantity) {
        System.out.println("Business Logic: Placing order...");
        return "Order placed for " + quantity + " " + product;
    }

}
