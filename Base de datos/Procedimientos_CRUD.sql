--------------------------------   Procedimientos C.R.U.D   --------------------------------
USE DB_PARQUEATEC;

-------------------- TABLA:  HORARIOESTACIONAMIENTO --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_HORARIOESTACIONAMIENTO (IN IN_horaInicio time, IN IN_horaFinal time, IN IN_dia varchar(45))
BEGIN
	INSERT INTO HorarioEstacionamiento (horaInicio,horaFinal,dia)
	VALUES(IN_horaInicio,IN_horaFinal,IN_dia);

END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_HORARIOESTACIONAMIENTO (IN IN_idHorario integer UNSIGNED)
BEGIN
	SELECT horaInicio,horaFinal,dia
	FROM HorarioEstacionamiento WHERE(idHorario=IN_idHorario);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_HORARIOESTACIONAMIENTO (IN IN_idHorario integer UNSIGNED, IN IN_horaInicio time, IN IN_horaFinal time, IN IN_dia varchar(45))
BEGIN
	UPDATE HorarioEstacionamiento
	SET horaInicio=IN_horaInicio,
	horaFinal=IN_horaFinal,
	dia=IN_dia
	WHERE idHorario=IN_idHorario;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_HORARIOESTACIONAMIENTO (IN IN_idHorario integer UNSIGNED)
BEGIN
	DELETE FROM HorarioEstacionamiento
	WHERE(idHorario=IN_idHorario);

END//
delimiter ;



-------------------- TABLA:  ESTACIONAMIENTO --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_ESTACIONAMIENTO (IN IN_nombre varchar(45), IN IN_ubicacion varchar(45), IN IN_activo bit, IN IN_imagen varchar(45))
BEGIN
	INSERT INTO Estacionamiento (nombre,ubicacion,activo,imagen)
	VALUES(IN_nombre,IN_ubicacion,IN_activo,IN_imagen);

END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_ESTACIONAMIENTO (IN IN_idEstacionamiento integer UNSIGNED)
BEGIN
	SELECT nombre,ubicacion,activo,imagen
	FROM Estacionamiento WHERE(idEstacionamiento=IN_idEstacionamiento);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_ESTACIONAMIENTO (IN IN_idEstacionamiento integer UNSIGNED, IN IN_nombre varchar(45), IN IN_ubicacion varchar(45), IN IN_activo bit, IN IN_imagen varchar(45))
BEGIN
	UPDATE Estacionamiento
	SET nombre=IN_nombre,
	ubicacion=IN_ubicacion,
	activo=IN_activo,
	imagen=IN_imagen
	WHERE idEstacionamiento=IN_idEstacionamiento;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_ESTACIONAMIENTO (IN IN_idEstacionamiento integer UNSIGNED)
BEGIN

	UPDATE Estacionamiento
	SET activo=0
	WHERE idEstacionamiento=IN_idEstacionamiento;

END//
delimiter ;



-------------------- TABLA:  ESTACIONAMIENTOXHORARIO --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_ESTACIONAMIENTOXHORARIO (IN IN_idHorario integer UNSIGNED, IN IN_idEstacionamiento integer UNSIGNED)
BEGIN
	INSERT INTO EstacionamientoxHorario (idHorario,idEstacionamiento)
	VALUES(IN_idHorario,IN_idEstacionamiento);

END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_ESTACIONAMIENTOXHORARIO (IN IN_idEstxHor integer UNSIGNED)
BEGIN
	SELECT idHorario,idEstacionamiento
	FROM EstacionamientoxHorario WHERE(idEstxHor=IN_idEstxHor);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_ESTACIONAMIENTOXHORARIO (IN IN_idEstxHor integer UNSIGNED, IN IN_idHorario integer UNSIGNED, IN IN_idEstacionamiento integer UNSIGNED)
BEGIN
	UPDATE EstacionamientoxHorario
	SET idHorario=IN_idHorario,
	idEstacionamiento=IN_idEstacionamiento
	WHERE idEstxHor=IN_idEstxHor;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_ESTACIONAMIENTOXHORARIO (IN IN_idEstxHor integer UNSIGNED)
BEGIN
	DELETE FROM EstacionamientoxHorario
	WHERE(idEstxHor=IN_idEstxHor);

END//
delimiter ;



-------------------- TABLA:  PROPIO --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_PROPIO (IN IN_imagen varchar(45), IN IN_idEstacionamiento integer UNSIGNED)
BEGIN
	INSERT INTO Propio (imagen,idEstacionamiento)
	VALUES(IN_imagen,IN_idEstacionamiento);

END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_PROPIO (IN IN_idEstacionamiento integer UNSIGNED)
BEGIN
	SELECT imagen,idEstacionamiento
	FROM Propio WHERE(idEstacionamiento=IN_idEstacionamiento);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_PROPIO (IN IN_imagen varchar(45), IN IN_idEstacionamiento integer UNSIGNED)
BEGIN
	UPDATE Propio
	SET imagen=IN_imagen
	WHERE IN_idEstacionamiento=IN_idEstacionamiento;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_PROPIO (IN IN_idPropio integer UNSIGNED)
BEGIN
	DELETE FROM Propio
	WHERE(idPropio=IN_idPropio);

END//
delimiter ;



-------------------- TABLA:  CONTRATADO --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_CONTRATADO (IN IN_archivoContrato varchar(45), IN IN_idEstacionamiento integer UNSIGNED)
BEGIN
	INSERT INTO Contratado (archivoContrato,idEstacionamiento)
	VALUES(IN_archivoContrato,IN_idEstacionamiento);

END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_CONTRATADO (IN IN_idEstacionamiento integer UNSIGNED)
BEGIN
	SELECT archivoContrato,idEstacionamiento
	FROM Contratado WHERE(idEstacionamiento=IN_idEstacionamiento);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_CONTRATADO (IN IN_archivoContrato varchar(45), IN IN_idEstacionamiento integer UNSIGNED)
BEGIN
	UPDATE Contratado
	SET archivoContrato=IN_archivoContrato
	WHERE idEstacionamiento=IN_idEstacionamiento;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_CONTRATADO (IN IN_idContratado integer UNSIGNED)
BEGIN
	DELETE FROM Contratado
	WHERE(idContratado=IN_idContratado);

END//
delimiter ;



-------------------- TABLA:  CONTACTOS --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_CONTACTOS (IN IN_nombre varchar(45), IN IN_idEstacionamiendo integer UNSIGNED, IN IN_telefono varchar(45))
BEGIN
	INSERT INTO Contactos (nombre,idContratado,telefono)
	VALUES(IN_nombre,(select idContratado from Contratado where idEstacionamiendo=IN_idEstacionamiendo),IN_telefono);

END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_CONTACTOS (IN IN_idEstacionamiendo integer UNSIGNED)
BEGIN
	SELECT C.nombre,C.telefono
	
	FROM Contactos C INNER JOIN Contratado EC ON C.idContratado=EC.idContratado
	WHERE(EC.idEstacionamiendo=IN_idEstacionamiendo);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_CONTACTOS (IN IN_nombre varchar(45), IN IN_idEstacionamiendo integer UNSIGNED, IN IN_telefono varchar(45))
BEGIN
	UPDATE Contactos
	SET nombre=IN_nombre,
	idContratado=(select idContratado from Contratado where idEstacionamiendo=IN_idEstacionamiendo),
	telefono=IN_telefono
	WHERE idEstacionamiendo=IN_idEstacionamiendo;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_CONTACTOS (IN IN_idEstacionamiendo integer UNSIGNED)
BEGIN   
    DELETE FROM Contactos
    WHERE Contactos.idContratado IN (SELECT idContratado FROM Contratado WHERE (idEstacionamiendo=IN_idEstacionamiendo));

END//
delimiter ;



-------------------- TABLA:  TIPOESPACIO --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_TIPOESPACIO (IN IN_nombre varchar(45))
BEGIN
	INSERT INTO TipoEspacio (nombre)
	VALUES(IN_nombre);

END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_TIPOESPACIO (IN IN_idTipoEspacio integer UNSIGNED)
BEGIN
	SELECT nombre
	FROM TipoEspacio WHERE(idTipoEspacio=IN_idTipoEspacio);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_TIPOESPACIO (IN IN_idTipoEspacio integer UNSIGNED, IN IN_nombre varchar(45))
BEGIN
	UPDATE TipoEspacio
	SET nombre=IN_nombre
	WHERE idTipoEspacio=IN_idTipoEspacio;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_TIPOESPACIO (IN IN_idTipoEspacio integer UNSIGNED)
BEGIN
	DELETE FROM TipoEspacio
	WHERE(idTipoEspacio=IN_idTipoEspacio);

END//
delimiter ;



-------------------- TABLA:  ESPACIO --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_ESPACIO (IN IN_rotulacion varchar(45), IN IN_idTipoEspacio integer UNSIGNED, IN IN_idEstacionamiento integer UNSIGNED)
BEGIN
	INSERT INTO Espacio (rotulacion,idTipoEspacio,idEstacionamiento)
	VALUES(IN_rotulacion,IN_idTipoEspacio,IN_idEstacionamiento);

END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_ESPACIO (IN IN_idEstacionamiento integer UNSIGNED)
BEGIN
	SELECT E.rotulacion,TP.nombre,E.idEstacionamiento, E.idEspacio
	
	FROM Espacio E INNER JOIN TipoEspacio TP ON E.idTipoEspacio=TP.idTipoEspacio
	WHERE(idEstacionamiento=IN_idEstacionamiento);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_ESPACIO (IN IN_idEspacio integer UNSIGNED, IN IN_rotulacion varchar(45), IN IN_idTipoEspacio integer UNSIGNED, IN IN_idEstacionamiento integer UNSIGNED)
BEGIN
	UPDATE Espacio
	SET rotulacion=IN_rotulacion,
	idTipoEspacio=IN_idTipoEspacio,
	idEstacionamiento=IN_idEstacionamiento
	WHERE idEspacio=IN_idEspacio;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_ESPACIO (IN IN_idEspacio integer UNSIGNED)
BEGIN
	DELETE FROM Espacio
	WHERE(idEspacio=IN_idEspacio);

END//
delimiter ;



-------------------- TABLA:  DEPARTAMENTO --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_DEPARTAMENTO (IN IN_nombre varchar(45), IN IN_codigo varchar(45), IN IN_descripcion varchar(45))
BEGIN
	INSERT INTO Departamento (nombre,codigo,descripcion)
	VALUES(IN_nombre,IN_codigo,IN_descripcion);

END//
delimiter ;

-- ------ SHOW
delimiter //

CREATE PROCEDURE MOSTRAR_DEPARTAMENTO (IN IN_codigo varchar(45))
BEGIN
	SELECT nombre,codigo,descripcion
	FROM Departamento WHERE(codigo=IN_codigo);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_DEPARTAMENTO (IN IN_idDepartamento integer UNSIGNED, IN IN_nombre varchar(45), IN IN_codigo varchar(45), IN IN_descripcion varchar(45))
BEGIN
	UPDATE Departamento
	SET nombre=IN_nombre,
	codigo=IN_codigo,
	descripcion=IN_descripcion
	WHERE idDepartamento=IN_idDepartamento;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_DEPARTAMENTO (IN IN_idDepartamento integer UNSIGNED)
BEGIN
	DELETE FROM Departamento
	WHERE(idDepartamento=IN_idDepartamento);

END//
delimiter ;



-------------------- TABLA:  TIPOFUNCIONARIO --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_TIPOFUNCIONARIO (IN IN_nombre varchar(45))
BEGIN
	INSERT INTO TipoFuncionario (nombre)
	VALUES(IN_nombre);

END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_TIPOFUNCIONARIO (IN IN_idTipoFuncionario integer UNSIGNED)
BEGIN
	SELECT nombre
	FROM TipoFuncionario WHERE(idTipoFuncionario=IN_idTipoFuncionario);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_TIPOFUNCIONARIO (IN IN_idTipoFuncionario integer UNSIGNED, IN IN_nombre varchar(45))
BEGIN
	UPDATE TipoFuncionario
	SET nombre=IN_nombre
	WHERE idTipoFuncionario=IN_idTipoFuncionario;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_TIPOFUNCIONARIO (IN IN_idTipoFuncionario integer UNSIGNED)
BEGIN
	DELETE FROM TipoFuncionario
	WHERE(idTipoFuncionario=IN_idTipoFuncionario);

END//
delimiter ;



-------------------- TABLA:  FUNCIONARIO --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_FUNCIONARIO (IN IN_cedula integer UNSIGNED, IN IN_nombre varchar(45), IN IN_apellido1 varchar(45), IN IN_apeliido2 varchar(45), IN IN_telefono integer UNSIGNED, IN IN_correoAlterno varchar(45), IN IN_correoInstitucional varchar(45), IN IN_discapacidad bit, IN IN_idTipoFuncionario integer UNSIGNED, IN IN_codDepartamento varchar(45), IN IN_activo bit)
BEGIN
	INSERT INTO Funcionario (cedula,nombre,apellido1,apeliido2,telefono,correoAlterno,correoInstitucional,discapacidad,idTipoFuncionario,idDepartamento,activo)
	VALUES(IN_cedula,IN_nombre,IN_apellido1,IN_apeliido2,IN_telefono,IN_correoAlterno,IN_correoInstitucional,IN_discapacidad,IN_idTipoFuncionario,(select idDepartamento from Departamento where (IN_codDepartamento=codigo) ),IN_activo);


END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_FUNCIONARIO (IN IN_cedula integer UNSIGNED)
BEGIN
	
	SELECT F.cedula,F.nombre,F.apellido1,F.apeliido2,F.telefono,F.correoAlterno,F.correoInstitucional,F.discapacidad,
    TF.nombre AS tipoFuncionario, D.codigo AS codigoDepartamento

	FROM Funcionario AS F INNER JOIN TipoFuncionario TF ON F.idTipoFuncionario=TF.idTipoFuncionario
                        INNER JOIN Departamento D ON F.idDepartamento=D.idDepartamento
    
    WHERE(F.activo=1 AND F.cedula=IN_cedula);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_FUNCIONARIO (IN IN_cedula integer UNSIGNED, IN IN_nombre varchar(45), IN IN_apellido1 varchar(45), IN IN_apeliido2 varchar(45), IN IN_telefono integer UNSIGNED, IN IN_correoAlterno varchar(45), IN IN_correoInstitucional varchar(45), IN IN_discapacidad bit, IN IN_idTipoFuncionario integer UNSIGNED, IN IN_codDepartamento varchar(45), IN IN_activo bit)
BEGIN
	UPDATE Funcionario
	SET nombre=IN_nombre,
	apellido1=IN_apellido1,
	apeliido2=IN_apeliido2,
	telefono=IN_telefono,
	correoAlterno=IN_correoAlterno,
	correoInstitucional=IN_correoInstitucional,
	discapacidad=IN_discapacidad,
	idTipoFuncionario=IN_idTipoFuncionario,
	idDepartamento=(select idDepartamento from Departamento where (IN_codDepartamento=codigo) ),
	activo=IN_activo
	WHERE cedula=IN_cedula;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_FUNCIONARIO (IN IN_cedula integer UNSIGNED)
BEGIN
	
	UPDATE Funcionario
	SET activo=0
	WHERE cedula=IN_cedula;

END//
delimiter ;



-------------------- TABLA:  HORARIOTRABAJO --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_HORARIOTRABAJO (IN IN_horaInicio time, IN IN_horaFinal time, IN IN_dia varchar(45))
BEGIN
	INSERT INTO HorarioTrabajo (horaInicio,horaFinal,dia)
	VALUES(IN_horaInicio,IN_horaFinal,IN_dia);

END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_HORARIOTRABAJO (IN IN_idHorario integer UNSIGNED)
BEGIN
	SELECT horaInicio,horaFinal,dia
	FROM HorarioTrabajo WHERE(idHorario=IN_idHorario);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_HORARIOTRABAJO (IN IN_idHorario integer UNSIGNED, IN IN_horaInicio time, IN IN_horaFinal time, IN IN_dia varchar(45))
BEGIN
	UPDATE HorarioTrabajo
	SET horaInicio=IN_horaInicio,
	horaFinal=IN_horaFinal,
	dia=IN_dia
	WHERE idHorario=IN_idHorario;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_HORARIOTRABAJO (IN IN_idHorario integer UNSIGNED)
BEGIN
	DELETE FROM HorarioTrabajo
	WHERE(idHorario=IN_idHorario);

END//
delimiter ;



-------------------- TABLA:  FUNCIONARIOXHORARIO --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_FUNCIONARIOXHORARIO (IN IN_idHorario integer UNSIGNED, IN IN_cedula integer UNSIGNED)
BEGIN
	INSERT INTO FuncionarioxHorario (idHorario,cedula)
	VALUES(IN_idHorario,IN_cedula);

END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_FUNCIONARIOXHORARIO (IN IN_idFunxHor integer UNSIGNED)
BEGIN
	SELECT idHorario,cedula
	FROM FuncionarioxHorario WHERE(idFunxHor=IN_idFunxHor);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_FUNCIONARIOXHORARIO (IN IN_idFunxHor integer UNSIGNED, IN IN_idHorario integer UNSIGNED, IN IN_cedula integer UNSIGNED)
BEGIN
	UPDATE FuncionarioxHorario
	SET idHorario=IN_idHorario,
	cedula=IN_cedula
	WHERE idFunxHor=IN_idFunxHor;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_FUNCIONARIOXHORARIO (IN IN_idFunxHor integer UNSIGNED)
BEGIN
	DELETE FROM FuncionarioxHorario
	WHERE(idFunxHor=IN_idFunxHor);

END//
delimiter ;



-------------------- TABLA:  VEHICULO --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_VEHICULO (IN IN_placa varchar(45))
BEGIN
	INSERT INTO Vehiculo (placa)
	VALUES(IN_placa);

END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_VEHICULO (IN IN_idVehiculo integer UNSIGNED)
BEGIN
	SELECT placa
	FROM Vehiculo WHERE(idVehiculo=IN_idVehiculo);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_VEHICULO (IN IN_idVehiculo integer UNSIGNED, IN IN_placa varchar(45))
BEGIN
	UPDATE Vehiculo
	SET placa=IN_placa
	WHERE idVehiculo=IN_idVehiculo;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_VEHICULO (IN IN_idVehiculo integer UNSIGNED)
BEGIN
	DELETE FROM Vehiculo
	WHERE(idVehiculo=IN_idVehiculo);

END//
delimiter ;



-------------------- TABLA:  FUNCIONARIOXVEHICULO --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_FUNCIONARIOXVEHICULO (IN IN_cedula integer UNSIGNED, IN IN_idVehiculo integer UNSIGNED)
BEGIN
	INSERT INTO FuncionarioxVehiculo (cedula,idVehiculo)
	VALUES(IN_cedula,IN_idVehiculo);

END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_FUNCIONARIOXVEHICULO (IN IN_idFunxVeh integer UNSIGNED)
BEGIN
	SELECT cedula,idVehiculo
	FROM FuncionarioxVehiculo WHERE(idFunxVeh=IN_idFunxVeh);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_FUNCIONARIOXVEHICULO (IN IN_idFunxVeh integer UNSIGNED, IN IN_cedula integer UNSIGNED, IN IN_idVehiculo integer UNSIGNED)
BEGIN
	UPDATE FuncionarioxVehiculo
	SET cedula=IN_cedula,
	idVehiculo=IN_idVehiculo
	WHERE idFunxVeh=IN_idFunxVeh;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_FUNCIONARIOXVEHICULO (IN IN_idFunxVeh integer UNSIGNED)
BEGIN
	DELETE FROM FuncionarioxVehiculo
	WHERE(idFunxVeh=IN_idFunxVeh);

END//
delimiter ;



-------------------- TABLA:  ROL --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_ROL (IN IN_nombre varchar(45))
BEGIN
	INSERT INTO Rol (nombre)
	VALUES(IN_nombre);

END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_ROL (IN IN_idRol integer UNSIGNED)
BEGIN
	SELECT nombre
	FROM Rol WHERE(idRol=IN_idRol);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_ROL (IN IN_idRol integer UNSIGNED, IN IN_nombre varchar(45))
BEGIN
	UPDATE Rol
	SET nombre=IN_nombre
	WHERE idRol=IN_idRol;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_ROL (IN IN_idRol integer UNSIGNED)
BEGIN
	DELETE FROM Rol
	WHERE(idRol=IN_idRol);

END//
delimiter ;



-------------------- TABLA:  USUARIO --------------------

-- ------ INSERT
delimiter //
CREATE PROCEDURE INSERTAR_USUARIO (IN IN_cedula integer UNSIGNED, IN IN_idRol integer UNSIGNED, IN IN_username varchar(45), IN IN_password varchar(45), IN IN_notificarAlterno bit)
BEGIN
	INSERT INTO Usuario (cedula,idRol,username,password,notificarAlterno)
	VALUES(IN_cedula,IN_idRol,IN_username,IN_password,IN_notificarAlterno);

END//
delimiter ;

-- ------ SHOW
delimiter //
CREATE PROCEDURE MOSTRAR_USUARIO (IN IN_cedula integer UNSIGNED)
BEGIN
	SELECT U.cedula,R.nombre,U.username,U.password,U.notificarAlterno
	FROM Usuario U INNER JOIN Rol R ON U.idRol = R.idRol
	WHERE(U.cedula=IN_cedula);

END//
delimiter ;

-- ------ UPDATE
delimiter //
CREATE PROCEDURE UPDATE_USUARIO (IN IN_idUsuario integer UNSIGNED, IN IN_cedula integer UNSIGNED, IN IN_idRol integer UNSIGNED, IN IN_username varchar(45), IN IN_password varchar(45), IN IN_notificarAlterno bit)
BEGIN
	UPDATE Usuario
	SET cedula=IN_cedula,
	idRol=IN_idRol,
	username=IN_username,
	password=IN_password,
	notificarAlterno=IN_notificarAlterno
	WHERE idUsuario=IN_idUsuario;

END//
delimiter ;

-- ------ DELETE
delimiter //
CREATE PROCEDURE BORRAR_USUARIO (IN IN_cedula integer UNSIGNED)
BEGIN
	DELETE FROM Usuario
	WHERE(cedula=IN_cedula);

END//
delimiter ;

-- ----- Activar Alterno
delimiter //
CREATE PROCEDURE ACTIVAR_ALTERNO (IN IN_cedula integer UNSIGNED)
BEGIN
	UPDATE Usuario
	SET notificarAlterno= 1
	WHERE cedula=IN_cedula;

END//
delimiter ;