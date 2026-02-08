
-- Orders
SELECT setval(
    'orders_id_seq',
    (SELECT MAX(id) FROM orders)
);

-- Order Items
SELECT setval(
    'order_items_id_seq',
    (SELECT MAX(id) FROM order_items)
);