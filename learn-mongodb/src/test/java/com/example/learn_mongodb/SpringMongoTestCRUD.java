package com.example.learn_mongodb;

import com.example.learn_mongodb.entity.Order;
import com.example.learn_mongodb.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.ArrayList;
import java.util.List;

import static org.springframework.test.util.AssertionErrors.assertEquals;

@SpringBootTest
public class SpringMongoTestCRUD {

    @Autowired
    private OrderRepository orderRepository;

    //CREATE
    @Test
    public void createOrder(){
        Order order = Order.builder()
                .status("Ready")
                .totalPrice(100.0)
                .quantity(10)
                .build();
        order = orderRepository.insert(order);
        System.out.println(order);
    }

    //READ
    @Test
    public void testGetOrder(){
        List<Order> orders = orderRepository.findByStatusAndQuantityGreaterThanEqualOrderByCreatedAtDesc("Ready", 2);
        orders.forEach(order -> System.out.println(order));

        //Custom Query
//        orderRepository.FindOrdersByStatusAboveAndPrice("Ready",2)
//                .forEach(System.out::println);
    }

    //UPDATE
    @Test
    public void updateTest(){
        Order order = orderRepository.findById("6a3fb1892eaad0a6d1ac0dfe").orElse(null);
        order.setStatus("Cancelled");

        order = orderRepository.save(order);
        assertEquals("Status Not Changed!!!","Cancelled", order.getStatus());

        System.out.println(order);

    }

    //DELETE
    @Test
    public void deleteOrder(){
        List<Order> orderList = orderRepository.FindOrdersByStatusAboveAndPrice("Ready",2);
        orderRepository.deleteAll(orderList);
    }

    //Pagination Example
    @Test
    public void createBulkRecords(){
        List<Order> orders = new ArrayList<>();
        for(int i=1; i<=10; i++){
            Order order = Order.builder()
                    .status("Ready")
                    .totalPrice(100.0*i)
                    .quantity(10*i)
                    .build();
            orders.add(order);
        }
        orderRepository.insert(orders);
    }

    @Test
    public void getLimitedData(){
        PageRequest pageRequest = PageRequest.of(0,5,
                Sort.by(Sort.Direction.DESC,"totalPrice"));

        Page<Order> page = orderRepository.findAll(pageRequest);
        List<Order> orders = page.toList();

        orders.forEach(System.out::println);
    }
}
