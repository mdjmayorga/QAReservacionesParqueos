USE DB_PARQUEATEC;

--      PROCEDIMIENTOS DE LÓGICA.

-- INFORME DETALLADO DE LOS ESTACIONAMIENTOS.
delimiter //
CREATE PROCEDURE INFORME_ESTACIONAMIENTOS ()
BEGIN

	SELECT E.idEstacionamiento,E.nombre,E.ubicacion,E.activo,E.imagen,"Propio" AS tipoEstacionamiento
	FROM Estacionamiento AS E INNER JOIN Propio AS P ON P.idEstacionamiento = E.idEstacionamiento

    UNION

    SELECT E.idEstacionamiento,E.nombre,E.ubicacion,E.activo,E.imagen,"Contratado" AS tipoEstacionamiento
	FROM Estacionamiento AS E INNER JOIN Contratado AS C ON C.idEstacionamiento = E.idEstacionamiento;

END//
delimiter ;


-- INFORME DETALLADO DE LOS FUNCIONARIOS ORDENADOS
delimiter //
CREATE PROCEDURE INFORME_FUNCIONARIOS ()
BEGIN
	
    SELECT F.cedula,F.nombre,F.apellido1,F.apeliido2,F.telefono,F.correoAlterno,F.correoInstitucional,F.discapacidad,
    TF.nombre AS tipoFuncionario,
    D.nombre AS departamento, D.codigo AS codigoDepartamento

	FROM Funcionario AS F INNER JOIN TipoFuncionario TF ON F.idTipoFuncionario=TF.idTipoFuncionario
                        INNER JOIN Departamento D ON F.idDepartamento=D.idDepartamento
    WHERE(F.activo=1)
    ORDER BY departamento;

END//
delimiter ;

-- INFORME DETALLADO DE LAS FRANJAS HORARIA
delimiter //
CREATE PROCEDURE INFORME_FRANJAS ()
BEGIN

    SELECT H.horaInicio, H.horaFinal, H.dia, COUNT(FxH.idHorario) AS cantidad
	from HorarioTrabajo H INNER JOIN FuncionarioxHorario FxH ON H.idHorario=FxH.idHorario
	ORDER BY H.horaInicio;
	
END//
delimiter ;


-- INFORME DETALLADO DE LOS FUNCIONARIOS DEPARTAMENTO
delimiter //
CREATE PROCEDURE INFORME_FUNCIONARIOS_DEP (IN IN_codDepartamento varchar(45))
BEGIN
	
    SELECT F.cedula,F.nombre,F.apellido1,F.apeliido2,F.telefono,F.correoAlterno,F.correoInstitucional,F.discapacidad,
    TF.nombre AS tipoFuncionario, D.nombre AS departamento

	FROM Funcionario AS F INNER JOIN TipoFuncionario TF ON F.idTipoFuncionario=TF.idTipoFuncionario
                        INNER JOIN Departamento D ON F.idDepartamento=D.idDepartamento
						
    WHERE(F.activo=1 AND IN_codDepartamento=D.codigo);

END//
delimiter ;


-- --------------------------------------------------- PROCEDIMIENTOS EXTRAS

-- INSERTAR LOS HORARIOS AL FUNCIONARIO

delimiter //
CREATE PROCEDURE INSERTAR_HORARIOFUNCIONARIO (IN IN_cedula integer UNSIGNED, IN IN_horaInicio time, IN IN_horaFinal time, IN IN_dia varchar(45))
BEGIN
	
    IF (SELECT COUNT(idHorario) FROM HorarioTrabajo WHERE(horaInicio=IN_horaInicio,horaFinal=IN_horaFinal,dia=IN_dia) )<1 THEN
		CALL INSERTAR_HORARIOTRABAJO (IN_horaInicio,IN_horaFinal,IN_dia);
		
	END IF;
	
	SELECT @codHorario := idHorario FROM HorarioTrabajo WHERE(horaInicio=IN_horaInicio,horaFinal=IN_horaFinal,dia=IN_dia);
	
	CALL INSERTAR_FUNCIONARIOXHORARIO (@codHorario,IN_cedula);	

END//
delimiter ;


-- INSERTAR LOS VEHICULOS AL FUNCIONARIO

delimiter //
CREATE PROCEDURE INSERTAR_VEHICULOFUNCIONARIO (IN IN_cedula integer UNSIGNED, IN IN_placa varchar(45))
BEGIN
	
    IF (SELECT COUNT(idVehiculo) FROM Vehiculo WHERE(placa=IN_placa) )<1 THEN
		CALL INSERTAR_VEHICULO (IN_placa);
		
	END IF;
	
	SELECT @codVehiculo := idVehiculo FROM Vehiculo WHERE(placa=IN_placa);
	
	CALL INSERTAR_FUNCIONARIOXVEHICULO (IN_cedula,@codVehiculo);	

END//
delimiter ;


-- BORRAR VEHICULOS POR FUNCIONARIO

delimiter //
CREATE PROCEDURE BORRAR_VEHICULOSFUNCIONARIO (IN IN_cedula integer UNSIGNED)
BEGIN
	DELETE FROM FuncionarioxVehiculo
	WHERE(cedula=IN_cedula);

END//
delimiter ;

-- BORRAR HORARIOS POR FUNCIONARIO

delimiter //
CREATE PROCEDURE BORRAR_HORARIOSFUNCIONARIO (IN IN_cedula integer UNSIGNED)
BEGIN
	DELETE FROM FuncionarioxHorario
	WHERE(cedula=IN_cedula);

END//
delimiter ;



-- AGREGAR HORARIOS A ESTACIONAMIENTO

delimiter //
CREATE PROCEDURE INSERTAR_HORARIOSESTACIONAMIENTO (IN IN_idEstacionamiento integer UNSIGNED, IN IN_horaInicio time, IN IN_horaFinal time, IN IN_dia varchar(45))
BEGIN
	
    IF (SELECT COUNT(idHorario) FROM HorarioEstacionamiento WHERE(horaInicio=IN_horaInicio,horaFinal=IN_horaFinal,dia=IN_dia) )<1 THEN
		CALL INSERTAR_HORARIOESTACIONAMIENTO (IN_horaInicio,IN_horaFinal,IN_dia);
		
	END IF;
	
	SELECT @codHorario := idHorario FROM HorarioEstacionamiento WHERE(horaInicio=IN_horaInicio,horaFinal=IN_horaFinal,dia=IN_dia);
	
	CALL INSERTAR_ESTACIONAMIENTOXHORARIO (@codHorario,IN_idEstacionamiento);	

END//
delimiter ;



-- BORRAR HORARIOS A ESTACIONAMIENTO

delimiter //
CREATE PROCEDURE BORRAR_HORARIOSESTACIONAMIENTO (IN IN_idEstacionamiento integer UNSIGNED)
BEGIN
	DELETE FROM EstacionamientoxHorario
	WHERE(idEstacionamiento=IN_idEstacionamiento);

END//
delimiter ;






-- MOSTRAR TODOS LOS USUARIOS.

delimiter //
CREATE PROCEDURE MOSTRAR_TODOS_USUARIOS ()
BEGIN
	SELECT R.nombre,U.username,U.password,U.notificarAlterno
	FROM Usuario U INNER JOIN Rol R ON U.idRol = R.idRol
				INNER JOIN Funcionario F ON F.cedula=U.cedula
	WHERE (F.activo=1);

END//
delimiter ;



-- ------ MOSTRAR TODOS LOS HORARIOS PARA CUALQUIER ESTACIONAMIENTO
delimiter //
CREATE PROCEDURE MOSTRAR_HORARIOS_EST (IN IN_idEstacionamiento integer UNSIGNED)
BEGIN
	SELECT H.horaInicio,H.horaFinal,H.dia
	FROM HorarioEstacionamiento H INNER JOIN EstacionamientoxHorario ExH ON ExH.idHorario = H.idHorario
	WHERE(ExH.idEstacionamiento=IN_idEstacionamiento);

END//
delimiter ;



-- LOGIN


delimiter //
CREATE PROCEDURE LOGIN (IN IN_username varchar(45), IN IN_password varchar(45))
BEGIN
	SELECT cedula
	FROM Usuario 
	WHERE(username=IN_username AND password=IN_password);

END//
delimiter ;





