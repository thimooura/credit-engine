CREATE TABLE transactions (
    id UUID PRIMARY KEY,
    face_value NUMERIC(19,4) NOT NULL,
    present_value NUMERIC(19,4) NOT NULL,
    currency VARCHAR(3) NOT NULL,
    asset_type VARCHAR(50) NOT NULL,
    settlement_date TIMESTAMP NOT NULL,
    created_at TIMESTAMP NOT NULL,
    version BIGINT NOT NULL
);
