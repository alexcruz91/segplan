--------------------------------------------------------
--  DDL for Procedure SP_CONSULTA_CON_PESO
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_CONSULTA_CON_PESO" 
(
P_PESO OUT NUMERIC,
P_PESO_MAXIMO OUT NUMERIC,
P_MENSALE_VALIDACION OUT VARCHAR
)
/***************************************************************************
Módulo: Reportes - Ficha Ebi
Creado por: Andrés Morales - SoftManagement S.A
Fecha Creación: 27/09/2021
Fecha Actualización:
Función: Consulta los pesos/tamaños para las validaciones al momento de la generación de archivos de gran tamaño

****************************************************************************/
IS
V_PESO VARCHAR(4);
BEGIN
    SELECT TO_NUMBER(ARGUMENTO) INTO P_PESO FROM SPDD_PARAMETRO_GENERAL WHERE NOMBRE = 'FICHA_EBI_LIMITE_VALIDACION';
    SELECT TO_NUMBER(ARGUMENTO) INTO P_PESO_MAXIMO FROM SPDD_PARAMETRO_GENERAL WHERE NOMBRE = 'FICHA_EBI_LIMITE_MAXIMO';
    SELECT ARGUMENTO INTO P_MENSALE_VALIDACION FROM SPDD_PARAMETRO_GENERAL WHERE NOMBRE = 'FICHA_EBI_MENSAJE_VALIDACION';
    --P_PESO:='20';
    --P_PESO_MAXIMO:='200';
    --P_MENSALE_VALIDACION:= 'El archivo supera el máximo permitido';
END;
  GRANT EXECUTE ON "SPDD"."SP_CONSULTA_CON_PESO" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_CONSULTA_CON_PESO" TO "SPDD_CONSULTA"
