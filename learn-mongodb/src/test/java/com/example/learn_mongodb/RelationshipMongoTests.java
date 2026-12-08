package com.example.learn_mongodb;

import com.example.learn_mongodb.entity.Address;
import com.example.learn_mongodb.entity.Order;
import com.example.learn_mongodb.entity.Product;
import com.example.learn_mongodb.repository.OrderRepository;
import com.example.learn_mongodb.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class RelationshipMongoTests {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ProductRepository productRepository;

    //CREATE
    @Test
    public void createOrder(){
        Product laptop = Product.builder()
                .name("Macbook")
                .price(190000.0)
                .category("Laptop")
                .build();

        Product phone = Product.builder()
                .name("iPhone 15 Pro")
                .price(140000.0)
                .category("Mobile Phones")
                .build();

        List<Product> products = productRepository.saveAll(List.of(laptop, phone));

        Order order = Order.builder()
                .status("Ready")
                .totalPrice(100.0)
                .quantity(10)
                .address(Address.builder()
                        .line1("Line 1 Address")
                        .city("Delhi")
                        .state("Delhi")
                        .country("India")
                        .zipCode("123456")
                        .build())
                .products(products)
                .build();
        order = orderRepository.insert(order);
        System.out.println(order);
    }

    @Test
    public void testFetchOrder(){
        //List<Order> orders = orderRepository.findByAddressCity("Delhi");
        List<Order> orders = orderRepository.findByCity("Delhi");
        orders.forEach(System.out::println);
    }
}
