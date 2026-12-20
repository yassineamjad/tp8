package edu.mlia.bank;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import java.time.DateTimeException;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
@Path("/banque/comptes")
@Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
@Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
public class JerseyComptes {
    private final Comptes comptes;

    public JerseyComptes(Comptes comptes) {
        this.comptes = comptes;
    }

    @GET
    public Response all() {
        GenericEntity<List<CompteDocument>> result = new GenericEntity<>(comptes.all()) {};
        return Response.ok(result).build();
    }

    @GET @Path("/{id}")
    public Response find(@PathParam("id") long id) {
        return comptes.find(id).map(value -> Response.ok(value).build())
                .orElseGet(() -> Response.status(404).build());
    }

    @POST
    public Response create(CompteDocument request, @Context UriInfo uri) {
        try {
            CompteDocument created = comptes.create(request);
            return Response.created(uri.getAbsolutePathBuilder().path(created.id.toString()).build())
                    .entity(created).build();
        } catch (IllegalArgumentException | DateTimeException error) {
            throw new BadRequestException(error);
        }
    }

    @PUT @Path("/{id}")
    public Response replace(@PathParam("id") long id, CompteDocument request) {
        try {
            return comptes.replace(id, request).map(value -> Response.ok(value).build())
                    .orElseGet(() -> Response.status(404).build());
        } catch (IllegalArgumentException | DateTimeException error) {
            throw new BadRequestException(error);
        }
    }

    @DELETE @Path("/{id}")
    public Response delete(@PathParam("id") long id) {
        return comptes.delete(id) ? Response.noContent().build() : Response.status(404).build();
    }
}
