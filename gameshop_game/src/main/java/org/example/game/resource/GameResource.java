package org.example.game.resource;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.example.game.model.Game;

import java.util.List;

@Path("/games")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class GameResource {

    @GET
    public List<Game> getAll() {
        return Game.listAll();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Long id) {
        Game game = Game.findById(id);
        if (game == null) {
            return Response.status(404).entity("Game not found").build();
        }
        return Response.ok(game).build();
    }

    @POST
    @Transactional
    public Response create(Game game) {
        game.id = null;
        if (game.stock == null) {
            game.stock = 0;
        }
        game.persist();
        return Response.status(201).entity(game).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response update(@PathParam("id") Long id, Game updates) {
        Game game = Game.findById(id);
        if (game == null) {
            return Response.status(404).entity("Game not found").build();
        }
        
        if (updates.title != null) game.title = updates.title;
        if (updates.genre != null) game.genre = updates.genre;
        if (updates.platform != null) game.platform = updates.platform;
        if (updates.price != null) game.price = updates.price;
        if (updates.stock != null) game.stock = updates.stock;
        
        return Response.ok(game).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Long id) {
        Game game = Game.findById(id);
        if (game == null) {
            return Response.status(404).entity("Game not found").build();
        }
        game.delete();
        return Response.noContent().build();
    }
}
