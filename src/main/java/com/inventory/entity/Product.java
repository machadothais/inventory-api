package com.inventory.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

@Entity
@Table(name = "product")
public class Product extends PanacheEntity {

    @NotBlank
    public String code;

    @NotBlank
    public String name;

    @NotNull
    @Positive
    public BigDecimal price;
}

