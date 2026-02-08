package com.inventory.resource;

import com.inventory.DTO.ProductionPlanResponse;
import com.inventory.service.ProductionPlanService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/api/production-plan")
@Produces(MediaType.APPLICATION_JSON)
public class ProductionPlanResource {

    @Inject
    ProductionPlanService service;

    @GET
    public ProductionPlanResponse calculate() {
        return service.calculate();
    }
}
