CREATE TABLE IF NOT EXISTS order_schema.orders (
    id              BIGSERIAL PRIMARY KEY,
    user_id         BIGINT NOT NULL,
    status          VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    total_amount    DECIMAL(12,2) NOT NULL,
    shipping_address TEXT,
    notes           TEXT,
    created_at      TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS order_schema.order_items (
    id              BIGSERIAL PRIMARY KEY,
    order_id        BIGINT NOT NULL REFERENCES order_schema.orders(id) ON DELETE CASCADE,
    product_id      BIGINT NOT NULL,
    product_name    VARCHAR(255) NOT NULL,
    price           DECIMAL(12,2) NOT NULL,
    quantity        INTEGER NOT NULL,
    subtotal        DECIMAL(12,2) NOT NULL
);

CREATE INDEX idx_orders_user_id ON order_schema.orders(user_id);
CREATE INDEX idx_orders_status ON order_schema.orders(status);
CREATE INDEX idx_orders_created_at ON order_schema.orders(created_at DESC);
CREATE INDEX idx_order_items_order_id ON order_schema.order_items(order_id);
CREATE INDEX idx_order_items_product_id ON order_schema.order_items(product_id);