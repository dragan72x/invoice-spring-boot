-- Create tables
create table customer
(
    id         bigserial
        primary key,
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

create table issuer
(
    id              bigserial
        primary key,
    companyname     varchar(255),
    vatnumber       varchar(255),
    name            varchar(255),
    companyaddress  varchar(255),
    companyaddress2 varchar(255),
    companycountry  varchar(255),
    email           varchar(255),
    phone           varchar(255),
    web             varchar(255),
    bankgiro        varchar(255),
    swish           varchar(255),
    clearingnummer  varchar(255),
    kontonummer     varchar(255),
    reference       varchar(255),
    is_active       boolean,
    created    date default CURRENT_DATE not null
);

create table contract
(
    id           bigserial
        primary key,
    rate         bigint,
    is_default   boolean,
    customer     bigint
        constraint customer
            references customer,
    created      date default CURRENT_DATE not null,
    valid_from   date                      not null,
    completed    date,
    payment_term varchar(255)
);


create table invoice
(
    id       bigserial
        primary key,
    issuer   bigint
        references issuer,
    customer bigint
        references customer,
    created  date default CURRENT_DATE not null,
    due      date,
    executed date,
    subtotal numeric,
    vat      numeric,
    total    numeric
);

-- auto-generated definition
create table invoice_item
(
    id          bigserial
        primary key,
    description varchar(255),
    quantity    varchar(255),
    rate        varchar(255),
    invoice     bigint
        references invoice
);
