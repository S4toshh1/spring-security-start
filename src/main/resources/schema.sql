CREATE TABLE t_user(
    id int primary key,
    c_username varchar not null unique
);

CREATE TABLE t_user_password(
    id serial primary key,
    id_user int not null unique references t_user(id),
    c_password text
);

CREATE TABLE t_user_authority(
    id serial primary key,
    id_user int not null references t_user(id),
    c_authority varchar not null
);