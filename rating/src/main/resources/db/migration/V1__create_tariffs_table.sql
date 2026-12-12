CREATE TABLE tariffs (
    id UUID NOT NULL,
    tenant_id UUID NOT NULL,
    version INT NOT NULL,
    rate_book JSONB NOT NULL,
    PRIMARY KEY (tenant_id, id)
);