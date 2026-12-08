CREATE TABLE property_image (
    id CHAR(36) PRIMARY KEY,
    property_id VARCHAR(64) NOT NULL,
    storage_path VARCHAR(500) NOT NULL,
    sort_order INT NOT NULL DEFAULT 0,
    created_at DATETIME(6) NOT NULL,
    CONSTRAINT fk_property_image_property FOREIGN KEY (property_id) REFERENCES property (id)
);

CREATE INDEX idx_property_image_property ON property_image (property_id);

CREATE TABLE site_page (
    slug VARCHAR(40) PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    summary VARCHAR(1000) NOT NULL,
    body TEXT NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    updated_by VARCHAR(80) NULL
);
