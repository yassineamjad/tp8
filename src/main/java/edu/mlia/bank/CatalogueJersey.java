package edu.mlia.bank;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
import org.springframework.stereotype.Component;

@Component
@Path("/catalogue")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class CatalogueJersey {
    private final Catalogue model;
    CatalogueJersey(Catalogue model){this.model=model;}
    @GET @Path("/items") public Object items(@QueryParam("categoryId") Long group,@DefaultValue("0") @QueryParam("page") int page,@DefaultValue("50") @QueryParam("size") int size){return model.items(group,page,size);}
    @GET @Path("/items/{id}") public Object item(@PathParam("id") long id){return model.get(id);}
    @GET @Path("/categories/{id}/items") public Object categoryItems(@PathParam("id") long id,@DefaultValue("0") @QueryParam("page") int page,@DefaultValue("50") @QueryParam("size") int size){return model.items(id,page,size);}
    @GET @Path("/categories") public Object groups(@DefaultValue("0") @QueryParam("page") int page,@DefaultValue("50") @QueryParam("size") int size){return model.groups(page,size);}
    @POST @Path("/items") public Response create(Catalogue.Input input){return Response.status(201).entity(model.save(null,input)).build();}
    @PUT @Path("/items/{id}") public Object update(@PathParam("id") long id,Catalogue.Input input){return model.save(id,input);}
    @DELETE @Path("/items/{id}") public Response delete(@PathParam("id") long id){model.delete(id);return Response.noContent().build();}
    @POST @Path("/categories") public Response createGroup(Catalogue.Input input){return Response.status(201).entity(model.saveGroup(null,input)).build();}
    @PUT @Path("/categories/{id}") public Object updateGroup(@PathParam("id") long id,Catalogue.Input input){return model.saveGroup(id,input);}
}
