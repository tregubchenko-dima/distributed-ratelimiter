--liquibase formatted sql
--changeset tregubchenko:initial

create table if not exists users (
    id          UUID,
    name        varchar,
    age         integer,
    version     bigint      default 0,
    constraint pk_template primary key (id)
);

--rollback drop table if not exists users cascade;