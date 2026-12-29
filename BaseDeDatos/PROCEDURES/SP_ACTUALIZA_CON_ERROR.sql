--------------------------------------------------------
--  DDL for Procedure SP_ACTUALIZA_CON_ERROR
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_ACTUALIZA_CON_ERROR" 
(
P_ID_SOLICITUD SPDD_BP_CONSOLIDADO_MAESTRO.ID_SOLICITUD%TYPE,
P_MENSAJE OUT VARCHAR2,
P_VALIDACION OUT INT
)
IS
/***************************************************************************
Módulo: Reportes - Ficha Ebi
Creado por: Andrés Morales - SoftManagement S.A
Fecha Creación: 27/09/2021
Fecha Actualización:
Función: En el caso de error al generar el archivo de gran tamaño actualiza el estado
****************************************************************************/
v_code NUMBER;
v_errm VARCHAR2(220);
BEGIN
    UPDATE SPDD_BP_CONSOLIDADO_MAESTRO
    SET 
        ESTADO = 1
    WHERE 
        ID_SOLICITUD = P_ID_SOLICITUD;
P_VALIDACION:=1;
P_MENSAJE:= 'SP_ACTUALIZA_CON_ERROR - ERROR' ;
EXCEPTION
    WHEN VALUE_ERROR THEN
        P_VALIDACION:=0;
        v_code := SQLCODE;
        v_errm := SUBSTR(SQLERRM, 1 , 2000);
        P_MENSAJE:= 'Error ' || v_code || ': ' || v_errm;
    WHEN OTHERS THEN
       P_VALIDACION:=0;
       v_code := SQLCODE;
       v_errm := SUBSTR(SQLERRM, 1 , 2000);
       P_MENSAJE:= 'Error ' || v_code || ': ' || v_errm;
END;
  GRANT EXECUTE ON "SPDD"."SP_ACTUALIZA_CON_ERROR" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_ACTUALIZA_CON_ERROR" TO "SPDD_CONSULTA"
