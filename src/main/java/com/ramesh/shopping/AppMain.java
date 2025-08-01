package com.ramesh.shopping;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AppMain {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService orderService = context.getBean(OrderService.class);

        orderService.addToCart("Laptop");
        System.out.println();

        orderService.placeOrder("ORD123");
        System.out.println();

        try {
            orderService.placeOrder("INVALID_ID");
        } catch (Exception e) {
            // exception already logged in aspect
        }

        context.close();
    }
}
