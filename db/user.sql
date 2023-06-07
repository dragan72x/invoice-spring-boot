create table admin
(
    id         bigserial    primary key,
    name       varchar(255),
    address    varchar(255),
    address2   varchar(255),
    zip        varchar(255),
    city       varchar(255),
    state      varchar(255),
    country    varchar(255),
    reference  varchar(255),
    is_default boolean,
    created    date default CURRENT_DATE not null
);

create table user
(
    id         bigserial    primary key,
    name       varchar(255),
    address    varchar(255),
    address2   varchar(255),
    zip        varchar(255),
    city       varchar(255),
    state      varchar(255),
    country    varchar(255),
    created    date default CURRENT_DATE not null
);

create table user_settings
(
    id         bigserial    primary key,

    user_id              bigserial
    settings_id          bigserial
    unconstrained_value  varchar(255)
    settings bigserial
    created    date default CURRENT_DATE not null
);


create table settings
(
    id         bigserial    primary key,
    name       varchar(255),
    address    varchar(255),
    address2   varchar(255),
    zip        varchar(255),
    city       varchar(255),
    state      varchar(255),
    country    varchar(255),
    created    date default CURRENT_DATE not null
);