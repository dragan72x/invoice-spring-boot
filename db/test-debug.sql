create table user_
(
    id      bigserial primary key,
    email   varchar(45),
    name    varchar(255),
    enabled boolean
);

