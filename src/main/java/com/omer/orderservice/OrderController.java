package com.omer.orderservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
public class OrderController {

    private final RestClient restClient;

    public OrderController(
            @Value("${product.service.url}") String productServiceUrl) {

        this.restClient = RestClient.create(productServiceUrl);
    }

    @GetMapping("/orders/1")
    public Order getOrder() {

        Product product = restClient.get()
                .uri("/products/1")
                .retrieve()
                .body(Product.class);

        return new Order(1, product);
    }

    public record Product(int id, String name, int price) {}

    public record Order(int orderId, Product product) {}
}