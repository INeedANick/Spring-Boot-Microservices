-- SHOPPING CARTS
INSERT INTO shopping_cart (id, user_id) VALUES (1, 1);
INSERT INTO shopping_cart (id, user_id) VALUES (2, 2);
INSERT INTO shopping_cart (id, user_id) VALUES (3, 4);

-- CART ITEMS
INSERT INTO cart_item (id, product_id, quantity, cart_id) VALUES (1, 1, 2, 1);
INSERT INTO cart_item (id, product_id, quantity, cart_id) VALUES (2, 2, 1, 1);

INSERT INTO cart_item (id, product_id, quantity, cart_id) VALUES (3, 3, 4, 2);

INSERT INTO cart_item (id, product_id, quantity, cart_id) VALUES (4, 1, 1, 3);
INSERT INTO cart_item (id, product_id, quantity, cart_id) VALUES (5, 4, 2, 3);
