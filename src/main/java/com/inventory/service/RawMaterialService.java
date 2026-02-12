package com.inventory.service;

import com.inventory.entity.RawMaterial;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class RawMaterialService {

    public List<RawMaterial> listAll() {
        return RawMaterial.listAll();
    }

    public RawMaterial findById(Long id) {
        return RawMaterial.findById(id);
    }

    @Transactional
    public RawMaterial create(RawMaterial rawMaterial) {
        rawMaterial.persist();
        return rawMaterial;
    }

    @Transactional
    public RawMaterial update(Long id, RawMaterial updated) {
        RawMaterial rm = RawMaterial.findById(id);
        if (rm == null) return null;
    
        RawMaterial existing = RawMaterial.find("code", updated.code).firstResult();
        if (existing != null && !existing.id.equals(id)) {
            throw new jakarta.persistence.PersistenceException("Duplicate code");
        }
    
        rm.code = updated.code;
        rm.name = updated.name;
        rm.stockQuantity = updated.stockQuantity;
        return rm;
    }

    @Transactional
    public boolean delete(Long id) {
        return RawMaterial.deleteById(id);
    }
}
