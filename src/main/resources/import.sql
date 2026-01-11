-- Reset tables to avoid duplicate entries
DELETE FROM order_item;
DELETE FROM orders;
DELETE FROM inventory;
DELETE FROM product;

-- Reset ID sequence
ALTER SEQUENCE product_id_seq RESTART WITH 1;
ALTER SEQUENCE inventory_id_seq RESTART WITH 1;
ALTER SEQUENCE orders_id_seq RESTART WITH 1;
ALTER SEQUENCE order_item_id_seq RESTART WITH 1;

-- Insert Products
INSERT INTO product (name, description) VALUES ('Laptop', 'High-end gaming laptop');
INSERT INTO product (name, description) VALUES ('Smartphone', 'Latest model smartphone');
INSERT INTO product (name, description) VALUES ('Tablet', '10-inch display tablet');

-- Insert Inventory for Products
INSERT INTO inventory (productId, quantity, minStock, location) VALUES (1, 50, 10, 101);
INSERT INTO inventory (productId, quantity, minStock, location) VALUES (2, 30, 5, 102);
INSERT INTO inventory (productId, quantity, minStock, location) VALUES (3, 20, 5, 103);
  -- Tablet

-- Insert Sample Orders
INSERT INTO orders (orderDate, deliveryDate, status) VALUES ('2024-02-10', '2024-02-15', 'CREATED');
INSERT INTO orders (orderDate, deliveryDate, status) VALUES ('2024-02-12', '2024-02-18', 'PROCESSING');

-- Insert Order Items
INSERT INTO order_item (order_id, productId, quantity) VALUES (1, 1, 2);
INSERT INTO order_item (order_id, productId, quantity) VALUES (1, 2, 1);
INSERT INTO order_item (order_id, productId, quantity) VALUES (2, 3, 1);
