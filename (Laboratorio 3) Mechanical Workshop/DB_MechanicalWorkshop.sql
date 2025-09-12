-- drop database if exists DB_MechanicalWorkshop;
create database DB_MechanicalWorkshop;
use DB_MechanicalWorkshop;

create table Repuestos (
    id_repuesto int auto_increment,
    nombre_repuesto varchar(50) not null,
    precio decimal(10, 2) not null,
    stock int not null,
    primary key (id_repuesto)
);

create table Clientes (
    id_cliente int auto_increment,
    nombre_cliente varchar(50) not null,
    apellido_cliente varchar(100),
    telefono varchar(9),
    direccion varchar(250),
    primary key (id_cliente)
);

create table Ventas (
    id_venta int auto_increment,
    fecha_venta datetime not null,
    total_venta decimal(10, 2) not null,
    id_cliente int,
    primary key (id_venta),
    foreign key (id_cliente) references Clientes(id_cliente)
);

create table Venta_Detalles (
    id_detalle int auto_increment,
    cantidad int not null,
    precio_unitario decimal(10, 2) not null,
    id_venta int,
    id_repuesto int,
    primary key (id_detalle),
    foreign key (id_venta) references Ventas(id_venta),
    foreign key (id_repuesto) references Repuestos(id_repuesto)
);

-- DATOS PARA ENTIDAD DE REPUESTOS
insert into Repuestos (nombre_repuesto, precio, stock) values
('Filtro de aceite', 15.50, 50),
('Pastillas de freno', 45.75, 30),
('Bujías', 8.20, 100),
('Correa de distribución', 95.00, 15),
('Aceite de motor 5W-30', 25.00, 60),
('Batería', 120.00, 10),
('Neumático 205/55R16', 85.50, 25),
('Amortiguador delantero', 75.00, 20),
('Faro delantero', 60.00, 5),
('Líquido de frenos', 12.30, 40);

-- DATOS PARA ENTIDAD DE CLIENTES
insert into Clientes (nombre_cliente, apellido_cliente, telefono, direccion) values
('Andrés', 'Valdés Mendoza', '3025-1234', 'Avenida La Castellana 2-10, Zona 9, Ciudad de Guatemala'),
('Carolina', 'Rivas Castro', '4587-6543', '15 Calle 5-89, Zona 10, Ciudad de Guatemala'),
('Diego', 'Santacruz Molina', '2254-3210', 'Residencial Las Nubes, Lote 15, Carretera a El Salvador'),
('Valeria', 'López Rivera', '5412-9876', 'Bulevar Los Próceres 22-89, Zona 10, Ciudad de Guatemala'),
('Sebastián', 'Fuentes García', '5030-5678', '4a. Calle 18-50, Zona 10, Ciudad de Guatemala'),
('Lucía', 'Guzmán Herrera', '3001-4321', 'Colonia San Nicolás, Casa 7B, Zona 4, Mixco'),
('Mateo', 'Chávez Romero', '5598-7654', 'Calle Real 5-11, Antigua Guatemala, Sacatepéquez'),
('Isabella', 'Soto Vásquez', '4056-1098', 'Ruta 1, Manzana L, Lote 3, San Miguel Petapa'),
('Javier', 'Pérez Morales', '3020-1122', 'Avenida Reforma 1-25, Apto 9C, Zona 9, Ciudad de Guatemala'),
('Camila', 'Morales Sosa', '5511-2233', 'Sector 8, Villa Hermosa I, San Miguel Petapa');

-- DATOS PARA ENTIDAD DE VENTAS
insert into Ventas (fecha_venta, total_venta, id_cliente) values
('2023-10-26 10:00:00', 100.25, 1),
('2023-10-26 11:30:00', 55.50, 2),
('2023-10-27 09:15:00', 250.00, 3),
('2023-10-27 14:00:00', 15.50, 4),
('2023-10-28 16:30:00', 45.75, 5),
('2023-10-29 10:00:00', 120.00, 6),
('2023-10-29 11:30:00', 85.50, 7),
('2023-10-30 09:15:00', 75.00, 8),
('2023-10-30 14:00:00', 60.00, 9),
('2023-10-31 16:30:00', 12.30, 10);

-- DATOS PARA ENTIDAD DE DETALLES DE VENTAS
insert into Venta_Detalles (cantidad, precio_unitario, id_venta, id_repuesto) values
(2, 50.12, 1, 1),
(1, 55.50, 2, 2),
(3, 83.33, 3, 3),
(1, 15.50, 4, 1),
(1, 45.75, 5, 2),
(1, 120.00, 6, 6),
(1, 85.50, 7, 7),
(1, 75.00, 8, 8),
(1, 60.00, 9, 9),
(1, 12.30, 10, 10);

select * from Repuestos;
select * from Clientes;
select * from Ventas;
select * from Venta_Detalles;