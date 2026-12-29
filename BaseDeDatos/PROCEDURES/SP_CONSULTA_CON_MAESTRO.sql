--------------------------------------------------------
--  DDL for Procedure SP_CONSULTA_CON_MAESTRO
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_CONSULTA_CON_MAESTRO" 
(P_USUARIO SPDD_BP_CONSOLIDADO_MAESTRO.USUARIO%TYPE,
datos_salida out sys_refcursor)
IS
/***************************************************************************
Módulo: Reportes - Ficha Ebi
Creado por: Andrés Morales - SoftManagement S.A
Fecha Creación: 27/09/2021
Fecha Actualización:
Función: Consulta los archivos que se enecuentran disponibles para la descarga por usuario
****************************************************************************/
BEGIN
open DATOS_SALIDA for
SELECT
    URL_DESCARGA_PUBLICA,
    URL_DESCARGA_PRIVADA,
    'Archivo Consolidado - ' || ROWNUM || ' - ' || TO_CHAR(FECHA_SOLICITUD,'DD/MM/YYYY') AS NOMBRE_ARCHIVO
FROM
    SPDD_BP_CONSOLIDADO_MAESTRO
WHERE 
    UPPER(trim(USUARIO)) = UPPER(trim(P_USUARIO))
AND ESTADO = 1;
END;
  GRANT EXECUTE ON "SPDD"."SP_CONSULTA_CON_MAESTRO" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_CONSULTA_CON_MAESTRO" TO "SPDD_CONSULTA"
