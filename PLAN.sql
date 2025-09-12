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

