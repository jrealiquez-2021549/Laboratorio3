-- drop database if exists DB_ProyectoSpringBoot;
create database DB_ProyectoSpringBoot;
use DB_ProyectoSpringBoot;

create table users (
	id int not null auto_increment,
    first_name varchar(50),
    last_name varchar(50),
    email varchar(100),
    primary key PK_id (id)
);

select * from users;