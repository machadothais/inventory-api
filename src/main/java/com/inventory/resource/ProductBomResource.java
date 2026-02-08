package com.inventory.resource;

import com.inventory.DTO.BomItemRequest;
import com.inventory.entity.ProductBom;
import com.inventory.service.ProductBomService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/products/{productId}/bom")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductBomResource {

    @Inject
    ProductBomService service;

    @GET
    public List<ProductBom> list(@PathParam("productId") Long productId) {
        return service.listByProduct(productId);
    }

    @POST
    public Response add(@PathParam("productId") Long productId, @Valid BomItemRequest req) {
        ProductBom created = service.addItem(productId, req);
        if (created == null) return Response.status(Response.Status.BAD_REQUEST).build();
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @PUT
    @Path("/{bomId}")
    public Response update(@PathParam("productId") Long productId,
                           @PathParam("bomId") Long bomId,
                           @Valid BomItemRequest req) {
        ProductBom updated = service.updateQuantity(productId, bomId, req);
        if (updated == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(updated).build();
    }

    @DELETE
    @Path("/{bomId}")
    public Response delete(@PathParam("productId") Long productId,
                           @PathParam("bomId") Long bomId) {
        boolean deleted = service.deleteItem(productId, bomId);
        if (!deleted) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.noContent().build();
    }
}
