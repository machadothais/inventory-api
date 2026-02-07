CREATE TABLE product (
    id SERIAL PRIMARY KEY,
    code VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(150) NOT NULL,
    price NUMERIC(15,2) NOT NULL CHECK (price > 0)
);

CREATE TABLE raw_material (
    id SERIAL PRIMARY KEY,
    code VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(150) NOT NULL,
    stock_quantity NUMERIC(15,2) NOT NULL CHECK (stock_quantity >= 0)
);

CREATE TABLE product_bom (
    id SERIAL PRIMARY KEY,
    product_id INT NOT NULL,
    raw_material_id INT NOT NULL,
    quantity_required NUMERIC(15,2) NOT NULL CHECK (quantity_required > 0),

    CONSTRAINT fk_product
        FOREIGN KEY(product_id) REFERENCES product(id) ON DELETE CASCADE,

    CONSTRAINT fk_raw_material
        FOREIGN KEY(raw_material_id) REFERENCES raw_material(id),

    CONSTRAINT uk_product_material UNIQUE(product_id, raw_material_id)
);
