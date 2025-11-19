INSERT INTO ff_user (
    id,
    name,
    document,
    role,
    phone,
    created_at,
    updated_at
)
VALUES (
           'e00d03cd-8c3f-4dcb-82db-60e173f5a49a',
           'Cliente Padrão - Não identificado',
           '392.276.370-79',
           'CUSTOMER',
           '00000000000',
           NOW(),
           NOW()
       );


select * from ff_user;

select * from ff_product;


select * from ff_order;


select * from ff_stock_movement;

SELECT * FROM ff_stock_movement m
WHERE m.id IN (
    SELECT MAX(m2.id) FROM ff_stock_movement m2
    WHERE m2.product_id = '0d10bfc0-d6a0-4041-8384-84086762975d' group by m2.product_id) order by m.id;

select * from ff_company;