CREATE TABLE date_overrides (
    override_date DATE PRIMARY KEY,
    max_capacity INT,
    standard_price DECIMAL(10, 2),
    trophy_price DECIMAL(10, 2),
    is_closed BOOLEAN
);

