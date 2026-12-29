UPDATE SPDD.SPDD_CONFIG_NOTIFICACION x
	SET x.MENSAJE='Ajustar el proyecto %s, %s, %s de la Entidad/AL %s,%s de acuerdo a las observaciones: %s'
	WHERE x.OPERACION_ORIGEN='SOLICITUD_AJUSTE_ACTUALIZA_PI';
/
UPDATE SPDD.SPDD_CONFIG_NOTIFICACION x
	SET x.MENSAJE='Ajustar el proyecto %s, %s, %s de la Entidad/AL %s, %s de acuerdo a las observaciones: %s'
	WHERE x.OPERACION_ORIGEN='SOLICITUD_AJUSTE_REGISTRO_PI';
/
COMMIT;
/