--------------------------------------------------------
--  DDL for Procedure SP_NOTIFICA_DESCARGA_ARCHIVO
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_NOTIFICA_DESCARGA_ARCHIVO" 
(
    P_ID_CONFIG_NOTIFICACION SPDD_CONFIG_NOTIFICACION.ID_CONFIG_NOTIFICACION%TYPE,
    datos_salida out sys_refcursor
)
AS
/***************************************************************************
Módulo: Reportes - Ficha Ebi
Creado por: Andrés Morales - SoftManagement S.A
Fecha Creación: 27/09/2021
Fecha Actualización:
Función: Notifica cuando los archivos de gran tamaño ya se encuentran disponibles para la descarga.
****************************************************************************/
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
       OPERACION_ORIGEN = 'DESCARGA_FICHAEBI';
END;
  GRANT EXECUTE ON "SPDD"."SP_NOTIFICA_DESCARGA_ARCHIVO" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_NOTIFICA_DESCARGA_ARCHIVO" TO "SPDD_CONSULTA"
