package org.example.customer.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.example.customer.model.CustomerEntity;
import org.example.customer.service.CustomerService;

import java.util.List;

@Path("/customers")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CustomerResource {

    @Inject
    CustomerService customerService;

    @GET
    public List<CustomerEntity> getAll() {
        return customerService.getAll();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        CustomerEntity customer = customerService.getById(id);

        if (customer == null) {
            return Response.status(404).entity("Customer not found").build();
        }

        return Response.ok(customer).build();
    }

    @POST
    public Response create(CustomerEntity customer) {
        CustomerEntity created = customerService.create(customer);
        return Response.status(201).entity(created).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, CustomerEntity updates) {
        CustomerEntity updated = customerService.update(id, updates);

        if (updated == null) {
            return Response.status(404).entity("Customer not found").build();
        }

        return Response.ok(updated).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        boolean removed = customerService.delete(id);

        if (!removed) {
            return Response.status(404).entity("Customer not found").build();
        }

        return Response.noContent().build();
    }
}
