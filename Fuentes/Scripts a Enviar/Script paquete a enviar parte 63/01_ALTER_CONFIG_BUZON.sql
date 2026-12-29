ALTER TABLE SPDD.SPDD_CONFIG_NOTIFICACION ADD DIAS_LIMITE NUMBER(1);
ALTER TABLE SPDD.SPDD_CONFIG_NOTIFICACION ADD DIAS_ALERTA NUMBER(1);
/
COMMENT ON COLUMN SPDD.SPDD_CONFIG_NOTIFICACION.DIAS_LIMITE IS 'Límite de días para responder la notificación en caso de que requiera acción';
COMMENT ON COLUMN SPDD.SPDD_CONFIG_NOTIFICACION.DIAS_ALERTA IS 'Límite de días para empezar a alertar vía correo antes de que supere los días límites de acción';
/