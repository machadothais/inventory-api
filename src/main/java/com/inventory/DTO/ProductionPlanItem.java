package com.inventory.DTO;

import java.math.BigDecimal;

public class ProductionPlanItem {
    public Long productId;
    public String productCode;
    public String productName;
    public BigDecimal unitPrice;
    public BigDecimal producibleQuantity;
    public BigDecimal totalValue;
}
