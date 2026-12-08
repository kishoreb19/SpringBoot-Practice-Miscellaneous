package com.example.learn_mongodb.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor @NoArgsConstructor
@Document(collection = "orders")
@Builder
@CompoundIndex(name = "idx_quantity_status", def = "{'quantity' : -1, 'status' : 1}")
@CompoundIndex(name = "idx_address_city", def = "{'address.city' : -1}")//-1 means DESC
public class Order {
    @Id
    private String id;

    private Integer quantity;
    private Double totalPrice;

    @Indexed
    private String status;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    //Embedding [De-normalization]
    private Address address;

    //Referencing [Normalization] (We don't have Cascading in MongoDB)
    @DBRef(lazy = true)
    private List<Product> products;
}
