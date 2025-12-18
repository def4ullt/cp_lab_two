package org.example.order.resource;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.example.order.client.*;
import org.example.order.dto.OrderEvent;
import org.example.order.model.Order;
import org.example.order.producer.OrderEventProducer;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderResource {

    @Inject
    @RestClient
    CustomerClient customerClient;

    @Inject
    @RestClient
    GameClient gameClient;

    @Inject
    OrderEventProducer eventProducer;


    @POST
    @Transactional
    public Response createOrder(CreateOrderRequest request) {

        CustomerDTO customer = customerClient.getCustomerById(request.customerId);
        if (customer == null) {
            return Response.status(404).entity("Customer not found").build();
        }

        GameDTO game = gameClient.getGameById(request.gameId);
        if (game == null) {
            return Response.status(404).entity("Game not found").build();
        }

        if (game.stock == null || game.stock <= 0) {
            return Response.status(400).entity("Game out of stock").build();
        }

        Order order = new Order(
                request.customerId,
                request.gameId,
                "CONFIRMED",
                game.price
        );

        order.persist();

        // Відправка події в Kafka
        OrderEvent orderEvent = new OrderEvent(
                order.id,
                order.customerId,
                order.gameId,
                order.status,
                order.totalPrice
        );
        eventProducer.sendOrderEvent(orderEvent);

        return Response.ok(order).build();
    }


    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        Order order = Order.findById(id);

        if (order == null) {
            return Response.status(404).entity("Order not found").build();
        }

        return Response.ok(order).build();
    }


    @GET
    public Response getAll() {
        return Response.ok(Order.listAll()).build();
    }


    @PUT
    @Path("/{id}/status")
    @Transactional
    public Response updateStatus(@PathParam("id") Long id, String newStatus) {
        Order order = Order.findById(id);

        if (order == null) {
            return Response.status(404).entity("Order not found").build();
        }

        order.status = newStatus;
        return Response.ok(order).build();
    }


    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = Order.deleteById(id);

        if (!deleted) {
            return Response.status(404).entity("Order not found").build();
        }

        return Response.noContent().build();
    }
}
