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


-- INSERT INTO invoice(nbr, issuer, customer, subtotal, vat, total)
-- VALUES (18264, 1, 1, 1, 1, 1);

-- CREATE TYPE month_enum AS ENUM (
--      'January',
--      'February',
--      'March',
--      'April',
--      'May',
--      'June',
--      'July',
--      'August',
--      'September',
--      'October',
--      'November',
--      'December'
-- );
create table working_hours
(
    id            bigserial primary key,
    year          int,
    month         month_enum,
    working_days  int,
    working_hours int
);

create table working_hours
(
    id            bigserial primary key,
    year          int,
    month         varchar(255),
    working_days  int,
    working_hours int
);


-- INSERT INTO invoice(year, month, working_days, working_hours)
-- VALUES (2024, January, 21, 168);

-- INSERT INTO invoice(year, month, working_days, working_hours)
-- VALUES (2024, 1, 21, 168);

INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'Januari', 21, 168);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'February', 20, 160);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'March', 23, 184);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'April', 18, 144);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'May', 21, 168);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'June', 19, 152);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'July', 21, 168);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'August', 23, 184);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'September', 21, 168);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'October', 22, 176);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'November', 22, 176);
INSERT INTO public.working_hours(year, month, working_days, working_hours)
VALUES (2024, 'December', 19, 152);

