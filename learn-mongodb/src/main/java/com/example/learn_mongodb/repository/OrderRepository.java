package com.example.learn_mongodb.repository;


import com.example.learn_mongodb.entity.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends MongoRepository<Order,String> {
    List<Order> findByStatusAndQuantityGreaterThanEqual(String status, Integer quantity);
    List<Order> findByStatusAndQuantityGreaterThanEqualOrderByCreatedAtDesc(String status, Integer quantity);

    @Query("{ 'status': ?0, 'totalPrice': { $gte: ?1 } }")
    List<Order> FindOrdersByStatusAboveAndPrice(String status, double minPrice);

    @Query("{ 'status': :#{#status}, 'quantity': { $gt: :#{#minQty} } }")
    List<Order> findActiveOrders(@Param("status") String status,
                                 @Param("minQty") int minQuantity);


    List<Order> findByAddressCity(String city);

    //Projection [1-Include 0-Exclude]
    //You cannot mix them (except for _id).
    @Query(value = "{'address.city' : ?0}", fields = "{ '_id' : 1, 'quantity' : 1, 'totalPrice' : 0}")
    List<Order> findByCity(String city);
}

