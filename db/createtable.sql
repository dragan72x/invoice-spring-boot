-- Create tables
create tablE organization
(
    id   SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    vat VARCHAR(100) NOT NULL UNIQUE
);

-- the one who handles the invoice, with correct permissions
create table invoice_user
(
    id      bigserial primary key,
    name    varchar(255),
    email   varchar(45),
    org     bigint references organization,
    enabled boolean
);

-- The consult who is doing the job
create table reference_user
(
    id      bigserial primary key,
    name    varchar(255),
    email   varchar(45),
    org     bigint references organization
);

create table role
(
    id   bigserial primary key,
    name varchar(50)  NOT NULL
);

create table user_role
(
    id              bigserial primary key,
    invoice_user    bigint references invoice_user,
    role            bigint references role
);

create table user_settings
(
    id                   bigserial primary key,
    invoice_user         bigint references invoice_user,
    org                  bigint references organization,
    key                  varchar(255),
    value                varchar(255)
);

-- create table settings
-- (
--     id      bigserial primary key,
--     key     varchar(255),
--     value   varchar(255),
--     created date default CURRENT_DATE not null
-- );

create table customer
(
    id         bigserial primary key,
    org        bigint references organization,
    name       varchar(255),
    vat        VARCHAR(100) NOT NULL,
    address    varchar(255),
    address2   varchar(255),
    zip        varchar(255),
    city       varchar(255),
    state      varchar(255),
    country    varchar(255),
    reference  varchar(255),
    is_default boolean,
    created    date default CURRENT_DATE
);

-- utfärdare så som opprganization :=)
create table issuer
(
    id             bigserial primary key,
    org            bigint references organization,
    invoice_user   bigint references invoice_user not null,
    customer       bigint references customer,
    companyname    varchar(255),
    vatnumber      varchar(255),
    name           varchar(255),
    address        varchar(255),
    address2       varchar(255),
    zip            varchar(255),
    city           varchar(255),
    state          varchar(255),
    country        varchar(255),
    email          varchar(255),
    phone          varchar(255),
    web            varchar(255),
    bankgiro       varchar(255),
    swish          varchar(255),
    clearingnummer varchar(255),
    kontonummer    varchar(255),
    reference      varchar(255),
    is_active      boolean,
    created        date default CURRENT_DATE
);

CREATE TABLE user_organization_mapping
(
    invoice_user    INT REFERENCES invoice_user, -- References the entire table
    org             INT REFERENCES organization, -- References the entire table
    issuer          INT REFERENCES issuer,      -- Assuming there's an 'issuers' table
    role            INT REFERENCES role,
    PRIMARY KEY (invoice_user, org)
);

create table contract
(
    id                 bigserial primary key,
    customer           bigint references customer,
    reference_user     bigint references reference_user,
    org                bigint references organization,
    rate               bigint,
    is_default         boolean,
    valid_from         date not null,
    completed          date,
    payment_term       varchar(255),
    created            date default (CURRENT_DATE)
);

create table invoice
(
    id           bigserial primary key,
    nbr          bigint not null,
    org          bigint references organization,
    issuer       bigint references issuer,
    invoice_user bigint references invoice_user,
    customer     bigint references customer,
    created      date default CURRENT_DATE,
    due          date,
    executed     date,
    subtotal     decimal,
    vat          decimal,
    total        decimal,
    CONSTRAINT unique_org_nbr UNIQUE (org, nbr)
);

create table invoice_item
(
    id          bigserial primary key,
    invoice     bigint references invoice,
    description varchar(255),
    quantity    int,
    rate        decimal,
    total       decimal
);


create table working_hours
(
    id            bigserial primary key,
    year          int,
    month         varchar(255),
    working_days  int,
    working_hours int
);