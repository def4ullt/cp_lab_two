package org.example.order.dto;

public class OrderEvent {
    public Long id;
    public Long customerId;
    public Long gameId;
    public String status;
    public Double totalPrice;

    public OrderEvent() {}

    public OrderEvent(Long id, Long customerId, Long gameId, String status, Double totalPrice) {
        this.id = id;
        this.customerId = customerId;
        this.gameId = gameId;
        this.status = status;
        this.totalPrice = totalPrice;
    }
}

