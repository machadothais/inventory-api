package com.inventory.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

@Entity
@Table(name = "product_bom")
public class ProductBom extends PanacheEntity {

    @ManyToOne
    @JoinColumn(name = "product_id")
    @NotNull
    public Product product;

    @ManyToOne
    @JoinColumn(name = "raw_material_id")
    @NotNull
    public RawMaterial rawMaterial;

    @NotNull
    @Positive
    public BigDecimal quantityRequired;
}
