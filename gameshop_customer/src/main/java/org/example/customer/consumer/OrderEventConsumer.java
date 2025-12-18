package org.example.customer.consumer;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.example.customer.model.CustomerEntity;
import org.example.customer.repository.CustomerRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

@ApplicationScoped
public class OrderEventConsumer {

    @Inject
    CustomerRepository customerRepository;

    @Incoming("order-created")
    @Transactional
    public void consumeOrderEvent(String json) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            OrderEventDTO event = mapper.readValue(json, OrderEventDTO.class);
            
            // Оновлюємо кількість замовлень у клієнта
            CustomerEntity customer = customerRepository.findById(event.customerId);
            if (customer != null) {
                customer.totalOrders++;
            }
        } catch (Exception e) {
            System.err.println("Failed to process order event: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // DTO для десеріалізації події
    public static class OrderEventDTO {
        public Long id;
        public Long customerId;
        public Long gameId;
        public String status;
        public Double totalPrice;
    }
}

