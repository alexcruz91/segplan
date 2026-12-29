--------------------------------------------------------
--  DDL for Procedure SP_NOTIFICA_CIERRE_SOLICITUD
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_NOTIFICA_CIERRE_SOLICITUD" 
(
    P_ID_CONFIG_NOTIFICACION SPDD_CONFIG_NOTIFICACION.ID_CONFIG_NOTIFICACION%TYPE,
    datos_salida out sys_refcursor
)
AS
/*
    Módulo: Inconsistencias
    Creado por: Andrés Morales - SoftManagement S.A
    Fecha Creación: 28/09/2021
    Fecha Actualización:
    Función: Consulta los parametros para notificar el cierre de solicitud
*/
BEGIN
    open datos_salida   for   
    SELECT
       MENSAJE,
       ASUNTO,
       OPERACION_ORIGEN,
       MODULO_ORIGEN
    FROM 
        SPDD_CONFIG_NOTIFICACION
    WHERE  
       --ID_CONFIG_NOTIFICACION = P_ID_CONFIG_NOTIFICACION;
       OPERACION_ORIGEN = 'JUSTIFICACION_INCONSISTENCIA';
END;
  GRANT EXECUTE ON "SPDD"."SP_NOTIFICA_CIERRE_SOLICITUD" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_NOTIFICA_CIERRE_SOLICITUD" TO "SPDD_CONSULTA"
