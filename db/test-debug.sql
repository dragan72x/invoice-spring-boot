-- create table user_settings
-- (
--     id           bigserial primary key,
--     invoice_user bigint references invoice_user,
-- --     settings_id bigint references settings,
--     key          varchar(255),
--     value        varchar(255)
-- --     created     date default CURRENT_DATE not null
-- );

-- DROP TABLE IF EXISTS   user_settings;
-- INSERT INTO public.user_settings(invoice_user, key, value)
-- INSERT INTO public.user_settings(invoice_user, key, value)
-- VALUES (1, 'INVOICE_INITIATED',  'false');
-- -- VALUES (1, 'DEFAULT_CUSTOMER',  '1');
-- -- VALUES (1, 'DEFAULT_INVOICE_NBR',  '18264');


INSERT INTO invoice(nbr, issuer, customer, subtotal, vat, total)
VALUES (18264, 1, 1, 1, 1, 1);