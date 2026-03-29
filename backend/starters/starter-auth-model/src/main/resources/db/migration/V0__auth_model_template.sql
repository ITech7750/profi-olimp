create table auth_user_template (
    user_id varchar(64) primary key,
    username varchar(100) not null unique,
    password_hash varchar(255) not null,
    status varchar(32) not null
);

