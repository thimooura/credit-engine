CREATE TABLE transactions (
                              id UUID PRIMARY KEY,
                              version INTEGER NOT NULL DEFAULT 0,
                              face_value DECIMAL(19,4) NOT NULL,
                              present_value DECIMAL(19,2) NOT NULL,
                              currency VARCHAR(3) NOT NULL,
                              asset_type VARCHAR(50) NOT NULL,
                              settlement_date TIMESTAMP NOT NULL,
                              created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_transactions_asset_type ON transactions(asset_type);
CREATE INDEX idx_transactions_settlement_date ON transactions(settlement_date);

COMMENT ON TABLE transactions IS 'Tabela que armazena as liquidações de ativos financeiros e cálculos de deságio';