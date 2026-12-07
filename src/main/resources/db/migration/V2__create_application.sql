CREATE TABLE application (
    id CHAR(36) PRIMARY KEY,
    reference_number VARCHAR(20) NOT NULL UNIQUE,
    status VARCHAR(20) NOT NULL,
    property_id VARCHAR(64) NOT NULL,
    room_type VARCHAR(20) NOT NULL,
    move_in_date DATE NOT NULL,
    full_name VARCHAR(120) NOT NULL,
    mobile_number VARCHAR(25) NOT NULL,
    email VARCHAR(254) NOT NULL,
    south_african_citizen BOOLEAN NOT NULL,
    nationality VARCHAR(60),
    study_status VARCHAR(20) NOT NULL,
    institution_name VARCHAR(150),
    funding_source VARCHAR(30) NOT NULL,
    funding_description VARCHAR(150),
    furniture_preference VARCHAR(20) NOT NULL,
    furniture_lease_confirmed BOOLEAN NOT NULL,
    emergency_contact_name VARCHAR(120) NOT NULL,
    emergency_contact_mobile VARCHAR(25) NOT NULL,
    emergency_contact_relationship VARCHAR(60) NOT NULL,
    privacy_notice_version VARCHAR(40) NOT NULL,
    consent_given_at DATETIME(6) NOT NULL,
    created_at DATETIME(6) NOT NULL,
    CONSTRAINT fk_application_property FOREIGN KEY (property_id) REFERENCES property (id)
);

CREATE INDEX idx_application_property ON application (property_id);
