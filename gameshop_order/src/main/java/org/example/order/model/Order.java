package org.example.order.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Order extends PanacheEntity {

    public Long customerId;
    public Long gameId;
    public String status;
    public Double totalPrice;

    public Order() {}

    public Order(Long customerId, Long gameId, String status, Double totalPrice) {
        this.customerId = customerId;
        this.gameId = gameId;
        this.status = status;
        this.totalPrice = totalPrice;
    }
}