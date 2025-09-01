CREATE TABLE products (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    price NUMERIC(10,2),
    vendor VARCHAR(255),
    json_data JSONB
);
