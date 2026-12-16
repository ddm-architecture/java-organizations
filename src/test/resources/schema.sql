CREATE TABLE IF NOT EXISTS organizations(
    id integer PRIMARY KEY,
    name text NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

