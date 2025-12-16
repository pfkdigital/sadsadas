CREATE TABLE orders (
    id UUID PRIMARY KEY,
    customer_id UUID NOT NULL,
    total_amount NUMERIC NOT NULL
)

CREATE TABLE order_items (
    id UUID PRIMARY KEY,
    order_id UUID NOT NULL REFERENCES orders,
    product_name UUID NOT NULL,
    quantity INTEGER NOT NULL,
    unit_price INTEGER NOT NULL
)