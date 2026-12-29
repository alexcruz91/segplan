--Los campos del pie de página Entidad y Subsecretaría se deben manejar por parámetros dentro del sistema
INSERT INTO SPDD.SPDD_PARAMETRO_GENERAL (CODIGO_PARAMETRO,NOMBRE,DESCRIPCION,ARGUMENTO,FECHA_MODIFICACION,FECHA_CREACION)
	VALUES ('19','ENTIDAD_REPORTES','Parámetro que mostrará la entidad en el pie de pagina de los reportes','Secretaría Distrital de Planeación',TIMESTAMP '2022-10-24 00:00:00.000000',TIMESTAMP '2022-10-24 00:00:00.000000');
INSERT INTO SPDD.SPDD_PARAMETRO_GENERAL (CODIGO_PARAMETRO,NOMBRE,DESCRIPCION,ARGUMENTO,FECHA_MODIFICACION,FECHA_CREACION)
	VALUES ('20','SUBSECRETARIA_REPORTES','Parámetro que mostrará la subsecretaria en el pie de pagina de los reportes','Subsecretaría de Planeación de la Inversión',TIMESTAMP '2022-10-24 00:00:00.000000',TIMESTAMP '2022-10-24 00:00:00.000000');
COMMIT;