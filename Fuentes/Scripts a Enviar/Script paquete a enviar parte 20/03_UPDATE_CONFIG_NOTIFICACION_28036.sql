UPDATE SPDD.SPDD_CONFIG_NOTIFICACION SET MENSAJE = 'La Entidad/AL %s,%s solicita control de calidad y aprobacion para el proyecto %s, %s, actividad %s, %s, %s, %s'
WHERE OPERACION_ORIGEN = 'SOLICITUD_APROBACION_UBICACION';
COMMIT;