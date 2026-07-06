MERGE INTO categories (id, name, description) KEY(id) VALUES (1, 'Electronics', 'Laptops, phones and accessories');
MERGE INTO categories (id, name, description) KEY(id) VALUES (2, 'Home', 'Home essentials and decor');

MERGE INTO users (id, username, email, password, role) KEY(id) VALUES (1, 'admin', 'admin@example.com', '$2a$10$slYQmyNdGzin7olVN3p5Be7DlH.PKZbv5H8KnzzVgXXbVxzy.Bn4e', 'ADMIN');
MERGE INTO users (id, username, email, password, role) KEY(id) VALUES (2, 'demo', 'demo@example.com', '$2a$10$slYQmyNdGzin7olVN3p5Be7DlH.PKZbv5H8KnzzVgXXbVxzy.Bn4e', 'USER');

MERGE INTO products (id, name, description, price, stock_quantity, category_id) KEY(id) VALUES (1, 'Laptop', '15-inch business laptop', 999.99, 12, 1);
MERGE INTO products (id, name, description, price, stock_quantity, category_id) KEY(id) VALUES (2, 'Smartphone', '5G smartphone', 699.00, 20, 1);
MERGE INTO products (id, name, description, price, stock_quantity, category_id) KEY(id) VALUES (3, 'Desk Lamp', 'LED desk lamp', 49.50, 30, 2);
