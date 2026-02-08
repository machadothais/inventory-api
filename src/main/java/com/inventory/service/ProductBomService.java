package com.inventory.service;

import com.inventory.DTO.BomItemRequest;
import com.inventory.entity.Product;
import com.inventory.entity.ProductBom;
import com.inventory.entity.RawMaterial;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class ProductBomService {

    public List<ProductBom> listByProduct(Long productId) {
        return ProductBom.list("product.id", productId);
    }

    @Transactional
    public ProductBom addItem(Long productId, BomItemRequest req) {
        Product product = Product.findById(productId);
        if (product == null) return null;

        RawMaterial rm = RawMaterial.findById(req.rawMaterialId);
        if (rm == null) return null;

        // evita duplicar material no mesmo produto
        ProductBom existing = ProductBom.find("product.id = ?1 and rawMaterial.id = ?2", productId, req.rawMaterialId)
                .firstResult();
        if (existing != null) {
            // se preferir, em vez de erro, você poderia atualizar a quantidade
            return null;
        }

        ProductBom bom = new ProductBom();
        bom.product = product;
        bom.rawMaterial = rm;
        bom.quantityRequired = req.quantityRequired;
        bom.persist();

        return bom;
    }

    @Transactional
    public ProductBom updateQuantity(Long productId, Long bomId, BomItemRequest req) {
        ProductBom bom = ProductBom.findById(bomId);
        if (bom == null) return null;

        if (bom.product == null || !bom.product.id.equals(productId)) return null;

        bom.quantityRequired = req.quantityRequired;
        return bom;
    }

    @Transactional
    public boolean deleteItem(Long productId, Long bomId) {
        ProductBom bom = ProductBom.findById(bomId);
        if (bom == null) return false;

        if (bom.product == null || !bom.product.id.equals(productId)) return false;

        bom.delete();
        return true;
    }
}
