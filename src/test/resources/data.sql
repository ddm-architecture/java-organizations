INSERT INTO organizations(id, name)
VALUES
    (1, 'Acme Corporation'),
(2, 'Globex Corporation'),
(3, 'Initech')
ON CONFLICT (id)
    DO NOTHING;

