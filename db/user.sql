-- create table roles
-- (
--     id         bigserial    primary key,
--     name       varchar(255),
--     address    varchar(255),
--     address2   varchar(255),
--     zip        varchar(255),
--     city       varchar(255),
--     state      varchar(255),
--     country    varchar(255),
--     reference  varchar(255),
--     is_default boolean,
--     created    date default CURRENT_DATE not null
-- );

-- create table admin
-- (
--     id         bigserial    primary key,
--     name       varchar(255),
--     address    varchar(255),
--     address2   varchar(255),
--     zip        varchar(255),
--     city       varchar(255),
--     state      varchar(255),
--     country    varchar(255),
--     reference  varchar(255),
--     is_default boolean,
--     created    date default CURRENT_DATE not null
-- );

create table invoice_user
(
    id      bigserial primary key,
    email   varchar(45),
    name    varchar(255),
    enabled boolean
);

create table role
(
    id   bigserial primary key,
    name varchar(255)
);

create table user_role
(
    id      bigserial primary key,
    user_id bigint references invoice_user,
    role_id bigint references role
);


create table user_settings
(
    id          bigserial primary key,
    user_id     bigint references user,
    settings_id bigint references settings,
    created     date default CURRENT_DATE not null
);

create table settings
(
    id          bigserial primary key,
    description varchar(255),
    created     date default CURRENT_DATE not null
);