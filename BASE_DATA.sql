-- CRIAR FAIR - FEIRA
INSERT INTO ff_address
(id, created_at, disabled_at, updated_at, city, complement, country, neighborhood, "number", state, street, zip_code)
VALUES('7d792eb9-e2e8-4017-8339-df7eb964732f'::uuid, '2025-07-20 17:26:36.743', NULL, '2025-07-20 17:26:36.762', 'Cascavel', NULL, NULL, 'Centro', '2323', 'PR', 'Barão do Cerro Azul, 1152', '85801080');

INSERT INTO ff_fair
(id, created_at, disabled_at, updated_at, active, description, end_at, "name", start_at, validation_performed, address_id)
VALUES('d2b3b5cf-4047-4920-b197-137bba52825e'::uuid, '2025-07-20 17:26:36.743', NULL, '2025-07-20 17:26:36.763', true, 'Feira tipica realizada no centro da cidade', '20:00:00', 'Feira-Centro', '14:00:00', true, '7d792eb9-e2e8-4017-8339-df7eb964732f'::uuid);

-- CRIAR OS PLANOS BASE

-- 1. TRIAL Plan
INSERT INTO FF_COMPANY_PLAN (NAME, DESCRIPTION, TYPE, STATUS, EXPIRATION_TIME, PERCENTAGE,CREATED_AT,UPDATED_AT) 
VALUES ('Plano Trial', 'Plano de teste gratuito com funcionalidades limitadas por período determinado',
    'TRIAL', 'ACTIVE', 'ONE_MONTH', 0.00, NOW(), NOW());

-- 2. WITH_POS_SUBSCRIPTION Plan
INSERT INTO FF_COMPANY_PLAN (NAME, DESCRIPTION, TYPE, STATUS, EXPIRATION_TIME, PERCENTAGE,CREATED_AT,UPDATED_AT) 
VALUES ('Plano POS Subscription','Plano com assinatura incluindo funcionalidades de Point of Sale (POS)',
    'WITH_POS_SUBSCRIPTION','ACTIVE','SIX_MONTHS', 2.0, NOW(), NOW());

-- 3. WITH_PIX_SUBSCRIPTION Plan
INSERT INTO FF_COMPANY_PLAN (NAME, DESCRIPTION, TYPE, STATUS, EXPIRATION_TIME, PERCENTAGE,CREATED_AT,UPDATED_AT) 
    VALUES ( 'Plano PIX Subscription', 'Plano com assinatura incluindo funcionalidades de pagamento via PIX', 
    'WITH_PIX_SUBSCRIPTION', 'ACTIVE', 'SIX_MONTHS', 1.80, NOW(), NOW()
);
