package com.inventory.service;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
public class ProductionPlanServiceTest {

    @Inject
    ProductionPlanService service;

    @Test
    void shouldReturnPlan() {
        var result = service.calculate();

        assertNotNull(result);
    }
}

