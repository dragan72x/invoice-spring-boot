create table customer
(
    id   integer generated always as identity
        primary key,
    name text,
    address text,
    address2   text    default '-'::text,
    zip        text,
    city       text,
    state      text,
    country    text,
    reference  text,
    is_default boolean default false
);


