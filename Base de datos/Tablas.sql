
CREATE DATABASE DB_PARQUEATEC;
USE DB_PARQUEATEC;

--							TABLAS PARQUEATEC							--


-- ************************************** HorarioEstacionamiento

CREATE TABLE HorarioEstacionamiento(
 idHorario  integer UNSIGNED AUTO_INCREMENT NOT NULL ,
 horaInicio time NOT NULL ,
 horaFinal  time NOT NULL ,
 dia        varchar(45) NOT NULL ,

PRIMARY KEY (idHorario)
);


-- ************************************** Estacionamiento

CREATE TABLE Estacionamiento(
 idEstacionamiento integer UNSIGNED AUTO_INCREMENT NOT NULL ,
 nombre            varchar(45) NOT NULL ,
 ubicacion         varchar(45) NOT NULL ,
 activo            bit NOT NULL ,
 imagen            varchar(45) NOT NULL ,

PRIMARY KEY (idEstacionamiento)
);


-- ************************************** EstacionamientoxHorario

CREATE TABLE EstacionamientoxHorario(
 idEstxHor         serial NOT NULL ,
 idHorario         integer UNSIGNED NOT NULL ,
 idEstacionamiento integer UNSIGNED NOT NULL ,

PRIMARY KEY (idEstxHor),
KEY FK_33 (idHorario),
CONSTRAINT FK_31 FOREIGN KEY FK_33 (idHorario) REFERENCES HorarioEstacionamiento (idHorario),
KEY FK_36 (idEstacionamiento),
CONSTRAINT FK_34 FOREIGN KEY FK_36 (idEstacionamiento) REFERENCES Estacionamiento (idEstacionamiento)
);


-- ************************************** Propio

CREATE TABLE Propio(
 idPropio          int UNSIGNED AUTO_INCREMENT NOT NULL ,
 imagen            varchar(45) NOT NULL ,
 idEstacionamiento integer UNSIGNED NOT NULL ,

PRIMARY KEY (idPropio),
KEY FK_129 (idEstacionamiento),
CONSTRAINT FK_127 FOREIGN KEY FK_129 (idEstacionamiento) REFERENCES Estacionamiento (idEstacionamiento)
);


-- ************************************** Contratado

CREATE TABLE Contratado(
 idContratado      int UNSIGNED AUTO_INCREMENT NOT NULL ,
 archivoContrato   varchar(45) NOT NULL ,
 idEstacionamiento integer UNSIGNED NOT NULL ,

PRIMARY KEY (idContratado),
KEY FK_137 (idEstacionamiento),
CONSTRAINT FK_135 FOREIGN KEY FK_137 (idEstacionamiento) REFERENCES Estacionamiento (idEstacionamiento)
);

-- ************************************** Contactos

CREATE TABLE Contactos(
 idContacto   int UNSIGNED AUTO_INCREMENT NOT NULL ,
 nombre       varchar(45) NOT NULL ,
 idContratado int UNSIGNED NOT NULL ,
 telefono     varchar(45) NOT NULL ,

PRIMARY KEY (idContacto),
KEY FK_145 (idContratado),
CONSTRAINT FK_143 FOREIGN KEY FK_145 (idContratado) REFERENCES Contratado (idContratado)
);



-- ************************************** TipoEspacio

CREATE TABLE TipoEspacio(
 idTipoEspacio integer UNSIGNED AUTO_INCREMENT NOT NULL ,
 nombre        varchar(45) NOT NULL ,

PRIMARY KEY (idTipoEspacio)
);

-- ************************************** Espacio

CREATE TABLE Espacio(
 idEspacio         integer UNSIGNED AUTO_INCREMENT NOT NULL ,
 rotulacion        varchar(45) NOT NULL ,
 idTipoEspacio     integer UNSIGNED NOT NULL ,
 idEstacionamiento integer UNSIGNED NOT NULL ,

PRIMARY KEY (idEspacio),
KEY FK_106 (idEstacionamiento),
CONSTRAINT FK_104 FOREIGN KEY FK_106 (idEstacionamiento) REFERENCES Estacionamiento (idEstacionamiento),
KEY FK_109 (idTipoEspacio),
CONSTRAINT FK_107 FOREIGN KEY FK_109 (idTipoEspacio) REFERENCES TipoEspacio (idTipoEspacio)
);


-- ************************************** Departamento

CREATE TABLE Departamento(
 idDepartamento integer UNSIGNED AUTO_INCREMENT NOT NULL ,
 nombre         varchar(45) NOT NULL ,
 codigo         varchar(45) NOT NULL ,
 descripcion    varchar(45) NOT NULL ,

PRIMARY KEY (idDepartamento)
);


-- ************************************** TipoFuncionario

CREATE TABLE TipoFuncionario(
 idTipoFuncionario integer UNSIGNED AUTO_INCREMENT NOT NULL ,
 nombre            varchar(45) NOT NULL ,

PRIMARY KEY (idTipoFuncionario)
);


-- ************************************** Funcionario

CREATE TABLE Funcionario(
 cedula              integer UNSIGNED NOT NULL ,
 nombre              varchar(45) NOT NULL ,
 apellido1           varchar(45) NOT NULL ,
 apeliido2           varchar(45) NOT NULL ,
 telefono            integer UNSIGNED NOT NULL ,
 correoAlterno       varchar(45) NOT NULL ,
 correoInstitucional varchar(45) NOT NULL ,
 discapacidad        bit NOT NULL ,
 idTipoFuncionario   integer UNSIGNED NOT NULL ,
 idDepartamento      integer UNSIGNED NOT NULL ,
 activo              bit NOT NULL ,

PRIMARY KEY (cedula),
KEY FK_118 (idDepartamento),
CONSTRAINT FK_116 FOREIGN KEY FK_118 (idDepartamento) REFERENCES Departamento (idDepartamento),
KEY FK_67 (idTipoFuncionario),
CONSTRAINT FK_65 FOREIGN KEY FK_67 (idTipoFuncionario) REFERENCES TipoFuncionario (idTipoFuncionario)
);

-- ************************************** HorarioTrabajo

CREATE TABLE HorarioTrabajo(
 idHorario  integer UNSIGNED AUTO_INCREMENT NOT NULL ,
 horaInicio time NOT NULL ,
 horaFinal  time NOT NULL ,
 dia        varchar(45) NOT NULL ,

PRIMARY KEY (idHorario)
);

-- ************************************** FuncionarioxHorario

CREATE TABLE FuncionarioxHorario(
 idFunxHor      serial NOT NULL ,
 idHorario      integer UNSIGNED NOT NULL ,
 cedula		   integer UNSIGNED NOT NULL ,

PRIMARY KEY (idFunxHor),
KEY FK_154 (idHorario),
CONSTRAINT FK_152 FOREIGN KEY FK_154 (idHorario) REFERENCES HorarioTrabajo (idHorario),
KEY FK_79 (cedula),
CONSTRAINT FK_77 FOREIGN KEY FK_79 (cedula) REFERENCES Funcionario (cedula)
);


-- ************************************** Vehiculo

CREATE TABLE Vehiculo(
 idVehiculo integer UNSIGNED AUTO_INCREMENT NOT NULL ,
 placa      varchar(45) NOT NULL ,

PRIMARY KEY (idVehiculo)
);


-- ************************************** FuncionarioxVehiculo

CREATE TABLE FuncionarioxVehiculo(
 idFunxVeh      serial NOT NULL ,
 cedula		   integer UNSIGNED NOT NULL ,
 idVehiculo     integer UNSIGNED NOT NULL ,

PRIMARY KEY (idFunxVeh),
KEY FK_85 (cedula),
CONSTRAINT FK_83 FOREIGN KEY FK_85 (cedula) REFERENCES Funcionario (cedula),
KEY FK_95 (idVehiculo),
CONSTRAINT FK_93 FOREIGN KEY FK_95 (idVehiculo) REFERENCES Vehiculo (idVehiculo)
);




-- ************************************** Rol

CREATE TABLE Rol(
 idRol  integer UNSIGNED AUTO_INCREMENT NOT NULL ,
 nombre varchar(45) NOT NULL ,

PRIMARY KEY (idRol)
);


-- ************************************** Usuario

CREATE TABLE Usuario(
 idUsuario        integer UNSIGNED AUTO_INCREMENT NOT NULL ,
 cedula		     integer UNSIGNED NOT NULL ,
 idRol            integer UNSIGNED NOT NULL ,
 username         varchar(45) NOT NULL ,
 password         varchar(45) NOT NULL ,
 notificarAlterno bit NOT NULL ,

PRIMARY KEY (idUsuario),
KEY FK_49 (idRol),
CONSTRAINT FK_47 FOREIGN KEY FK_49 (idRol) REFERENCES Rol (idRol),
KEY FK_70 (cedula),
CONSTRAINT FK_68 FOREIGN KEY FK_70 (cedula) REFERENCES Funcionario (cedula)
);
