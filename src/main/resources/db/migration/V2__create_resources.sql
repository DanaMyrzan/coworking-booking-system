CREATE TABLE resources (
    id UUID PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    CONSTRAINT chk_resources_name CHECK (LENGTH(TRIM(name)) > 0),
    description TEXT NOT NULL,
    CONSTRAINT chk_resources_description CHECK (LENGTH(TRIM(description)) > 0),
    type VARCHAR(30) NOT NULL,
    CONSTRAINT chk_resources_type CHECK (type IN ('WORKSTATION', 'MEETING_ROOM', 'PRIVATE_OFFICE')),
    capacity INTEGER NOT NULL,
    CONSTRAINT chk_resources_capacity CHECK (capacity > 0),
    hourly_rate NUMERIC(12,2) NOT NULL,
    CONSTRAINT chk_resources_hourly_rate CHECK (hourly_rate > 0),
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    CONSTRAINT chk_resources_status CHECK (status IN ('ACTIVE', 'INACTIVE')),
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);