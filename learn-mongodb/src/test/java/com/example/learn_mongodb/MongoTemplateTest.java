package com.example.learn_mongodb;

import com.example.learn_mongodb.entity.Order;
import com.example.learn_mongodb.entity.Product;
import org.bson.types.ObjectId;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.BasicQuery;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

import java.util.Date;
import java.util.List;


@SpringBootTest
public class MongoTemplateTest {
    //{IMPORTANT}
    //Make sure you import the correct dependencies
    //import org.springframework.data.mongodb.core.query.Criteria;
    //import org.springframework.data.mongodb.core.query.Query;

    @Autowired
    private MongoTemplate mongoTemplate;

    @Test
    public void getAllOrders(){
        mongoTemplate.findAll(Order.class)
                .forEach(System.out::println);
    }

    //Dynamic Queries
    @Test
    public void test1(){
        Query query = new Query(
                Criteria.where("status").is("pending")
                        .and("totalPrice").gte(100)
        );
        mongoTemplate.find(query,Order.class)
                .forEach(System.out::println);
    }

    @Test
    public void test2(){
        Query query = new Query(
                new Criteria().orOperator(
                        Criteria.where("totalPrice").lte(120),
                        Criteria.where("status").is("READY")
                )
        );
        //Projection
        query.fields().include("id","status","totalPrice");
        //Sorting
        query.with(Sort.by(Sort.Direction.DESC, "totalPrice"));
        //Limiting
        query.limit(2);
        mongoTemplate.find(query,Order.class)
                .forEach(System.out::println);
    }

    //Pagination
    @Test
    public void test3(){
        Query query = new Query(
                Criteria.where("status").in("pending", "Ready")
        );
        //Pagination
        Pageable pageable = PageRequest.of(0,5);
        query.with(pageable);

        mongoTemplate.find(query, Order.class)
                .forEach(System.out::println);
    }

    //Update Query
    @Test
    public void test4(){
        Query query = new Query(
                Criteria.where("status").is("Ready")
        );

        Update update = new Update()
                .set("status","Shipped")
                .set("updatedAt", new Date());

        mongoTemplate.updateMulti(query, update, Order.class);
        mongoTemplate.findAll(Order.class)
                .forEach(System.out::println);
    }

   //Native Query
    @Test
    void nativeMongoQuery() {
        String jsonQuery = "{"
                + "  'status': 'pending',"
                + "  '$or': ["
                + "    { 'totalPrice': { '$gte': 100 } },"
                + "    { 'quantity': { '$gt': 5 } }"
                + "  ]"
                + "}";

        BasicQuery query = new BasicQuery(jsonQuery);
        List<Order> orders = mongoTemplate.find(query, Order.class);
        orders.forEach(System.out::println);
    }
    //Query with DBRef
    @Test
    public void queryWithDBRef(){
        //Find the Product first
        Product product = mongoTemplate.findOne(
                Query.query(
                        Criteria.where("name").is("Macbook")
                ), Product.class
        );

        //Find the Order with the required product
        Query query = new Query(
                Criteria.where("products.$id").is(new ObjectId(product.getId()))
        );
        //Print the Orders
        mongoTemplate.find(query, Order.class)
                .forEach(System.out::println);
    }
}
