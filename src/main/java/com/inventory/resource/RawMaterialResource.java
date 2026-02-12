package com.inventory.resource;

import com.inventory.entity.RawMaterial;
import com.inventory.service.RawMaterialService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/raw-materials")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RawMaterialResource {

    @Inject
    RawMaterialService service;

    @GET
    public List<RawMaterial> list() {
        return service.listAll();
    }

    @GET
    @Path("/{id}")
    public Response get(@PathParam("id") Long id) {
        RawMaterial rm = service.findById(id);
        if (rm == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(rm).build();
    }

    @POST
    public Response create(@Valid RawMaterial rawMaterial) {
        RawMaterial created = service.create(rawMaterial);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Long id, @Valid RawMaterial rawMaterial) {
        try {
            RawMaterial updated = service.update(id, rawMaterial);
            if (updated == null) return Response.status(Response.Status.NOT_FOUND).build();
            return Response.ok(updated).build();
        } catch (jakarta.persistence.PersistenceException e) {
            return Response.status(Response.Status.CONFLICT)
                    .entity(new com.inventory.DTO.ErrorResponse("Raw material code already exists"))
                    .build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Long id) {
        boolean deleted = service.delete(id);
        if (!deleted) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.noContent().build();
    }
}
