package org.example.order.producer;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.example.order.dto.OrderEvent;
import com.fasterxml.jackson.databind.ObjectMapper;

@ApplicationScoped
public class OrderEventProducer {

    @Channel("order-created")
    Emitter<String> emitter;

    public void sendOrderEvent(OrderEvent event) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(event);
            emitter.send(json);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send order event", e);
        }
    }
}

