package com.inventory.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class BomItemRequest {

    @NotNull
    public Long rawMaterialId;

    @NotNull
    @Positive
    public BigDecimal quantityRequired;
}
