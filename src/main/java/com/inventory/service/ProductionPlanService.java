package com.inventory.service;

import com.inventory.DTO.ProductionPlanItem;
import com.inventory.DTO.ProductionPlanResponse;
import com.inventory.entity.Product;
import com.inventory.entity.ProductBom;
import com.inventory.entity.RawMaterial;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

@ApplicationScoped
public class ProductionPlanService {

    public ProductionPlanResponse calculate() {

        // 1) Carrega tudo
        List<Product> products = Product.listAll();
        List<RawMaterial> materials = RawMaterial.listAll();
        List<ProductBom> boms = ProductBom.listAll();

        // 2) Estoque disponível (map por rawMaterialId)
        Map<Long, BigDecimal> stock = new HashMap<>();
        for (RawMaterial rm : materials) {
            stock.put(rm.id, safe(rm.stockQuantity));
        }

        // 3) BOM agrupado por produto
        Map<Long, List<ProductBom>> bomByProduct = new HashMap<>();
        for (ProductBom bom : boms) {
            if (bom.product == null || bom.rawMaterial == null) continue;
            bomByProduct.computeIfAbsent(bom.product.id, k -> new ArrayList<>()).add(bom);
        }

        // 4) Ordena produtos por maior preço
        products.sort((a, b) -> safe(b.price).compareTo(safe(a.price)));

        List<ProductionPlanItem> planItems = new ArrayList<>();
        BigDecimal grandTotal = BigDecimal.ZERO;

        // 5) Para cada produto (do mais caro pro mais barato), calcula máximo produzível
        for (Product p : products) {

            List<ProductBom> bomItems = bomByProduct.getOrDefault(p.id, List.of());
            if (bomItems.isEmpty()) {
                // Sem BOM => não dá pra produzir (ou você pode tratar como "produzível infinito", mas não faz sentido)
                continue;
            }

            BigDecimal maxUnits = null;

            for (ProductBom bom : bomItems) {
                BigDecimal required = safe(bom.quantityRequired);
                if (required.compareTo(BigDecimal.ZERO) <= 0) {
                    maxUnits = BigDecimal.ZERO;
                    break;
                }

                BigDecimal available = stock.getOrDefault(bom.rawMaterial.id, BigDecimal.ZERO);

                // unidades possíveis por esse insumo = available / required
                BigDecimal possible = available.divide(required, 10, RoundingMode.FLOOR);

                if (maxUnits == null || possible.compareTo(maxUnits) < 0) {
                    maxUnits = possible;
                }
            }

            if (maxUnits == null) continue;

            // regra prática: vamos sugerir quantidade inteira (sem produção fracionada)
            BigDecimal producible = maxUnits.setScale(0, RoundingMode.FLOOR);

            if (producible.compareTo(BigDecimal.ZERO) <= 0) continue;

            // 6) Consome o estoque conforme a quantidade sugerida
            for (ProductBom bom : bomItems) {
                BigDecimal requiredTotal = safe(bom.quantityRequired).multiply(producible);
                Long rmId = bom.rawMaterial.id;
                stock.put(rmId, stock.getOrDefault(rmId, BigDecimal.ZERO).subtract(requiredTotal));
            }

            BigDecimal unitPrice = safe(p.price);
            BigDecimal totalValue = unitPrice.multiply(producible);

            ProductionPlanItem item = new ProductionPlanItem();
            item.productId = p.id;
            item.productCode = p.code;
            item.productName = p.name;
            item.unitPrice = unitPrice;
            item.producibleQuantity = producible;
            item.totalValue = totalValue;

            planItems.add(item);
            grandTotal = grandTotal.add(totalValue);
        }

        ProductionPlanResponse response = new ProductionPlanResponse();
        response.items = planItems;
        response.totalValue = grandTotal;
        return response;
    }

    private static BigDecimal safe(BigDecimal v) {
        return v == null ? BigDecimal.ZERO : v;
    }
}
