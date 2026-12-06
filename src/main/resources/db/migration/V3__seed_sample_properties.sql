-- Sample properties taken from the listings frontend (src/data/properties.js).
-- They are inactive until the business confirms the listing details.
-- To publish one: UPDATE property SET active = TRUE WHERE id = '<id>';
INSERT INTO property (id, name, area, city, active) VALUES
    ('hatfield-001', 'House 154 (Arcadia)', 'Arcadia', 'Pretoria', FALSE),
    ('hatfield-002', 'House 45 (Hatfield)', 'Hatfield', 'Pretoria', FALSE),
    ('pretoria-001', 'House 123 (Sunnyside)', 'Pretoria', 'Pretoria', FALSE),
    ('centurion-001', 'South Ridge Flats', 'Centurion', 'Pretoria', FALSE),
    ('midrand-001', 'House 24 (Midrand)', 'Midrand', 'Johannesburg', FALSE),
    ('sandton-001', 'House 20 (Morningside)', 'Sandton', 'Johannesburg', FALSE),
    ('hatfield-003', 'Student Plaza', 'Hatfield', 'Pretoria', FALSE),
    ('centurion-002', 'Centurion Heights', 'Centurion', 'Pretoria', FALSE),
    ('pretoria-002', 'House 98 (Arcadia)', 'Pretoria', 'Pretoria', FALSE),
    ('pretoria-003', 'House 97 (Arcadia)', 'Pretoria', 'Pretoria', FALSE),
    ('sandton-002', 'House 26 (Sandton)', 'Sandton', 'Johannesburg', FALSE);
