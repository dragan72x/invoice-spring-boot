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
create table users (
     id              bigserial    primary key,
     email           varchar(45) NOT NULL,
     name            varchar(255),
--      password   varchar(64) NOT NULL,
     enabled    boolean DEFAULT NULL,
);

create table roles (
     id         bigserial    primary key,
     name       varchar(255),

);

create table users_roles (
     user_id  bigint references user,
     role_id  bigint references role,
);



-- create table user
-- (
--     id         bigserial    primary key,
--     name       varchar(255),
--     address    varchar(255),
--     address2   varchar(255),
--     zip        varchar(255),
--     city       varchar(255),
--     state      varchar(255),
--     country    varchar(255),
--     created    date default CURRENT_DATE not null
-- );
--
-- create table user_settings
-- (
--     id         bigserial    primary key,
--     user_id              bigint references user,
--     settings_id          bigint references settings,
--     created              date default CURRENT_DATE not null
-- );
--
-- create table settings
-- (
--     id                bigserial    primary key,
--     description       varchar(255),
--     created           date default CURRENT_DATE not null
-- );