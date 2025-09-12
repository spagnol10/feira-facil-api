-- CRIAR FAIR - FEIRA
INSERT INTO ff_address
(id, created_at, disabled_at, updated_at, city, complement, country, neighborhood, "number", state, street, zip_code)
VALUES('7d792eb9-e2e8-4017-8339-df7eb964732f'::uuid, '2025-07-20 17:26:36.743', NULL, '2025-07-20 17:26:36.762', 'Cascavel', NULL, NULL, 'Centro', '2323', 'PR', 'Barão do Cerro Azul, 1152', '85801080');

INSERT INTO ff_fair
(id, created_at, disabled_at, updated_at, active, description, end_at, "name", start_at, validation_performed, address_id)
VALUES('d2b3b5cf-4047-4920-b197-137bba52825e'::uuid, '2025-07-20 17:26:36.743', NULL, '2025-07-20 17:26:36.763', true, 'Feira tipica realizada no centro da cidade', '20:00:00', 'Feira-Centro', '14:00:00', true, '7d792eb9-e2e8-4017-8339-df7eb964732f'::uuid);
