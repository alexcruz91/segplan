--------------------------------------------------------
--  DDL for Procedure SP_CONSULTA_ARCHIVO_TEMPORAL
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_CONSULTA_ARCHIVO_TEMPORAL" 
(
    P_ID_TIPO INT,
    P_ID_PROY_INVERSION SPDD_BP_PROY_INV_FILE_ARBOL.id_proy_inversion%type,
    datos_salida out sys_refcursor
)
AS
BEGIN 
    /*
        Condición:
        El parámetro "P_ID_TIPO" define la tabla de consulta, 
        Cuando su valor sea 1 será "SPDD_BP_PROY_INV_FILE_ARBOL" árbol de problemas. 
        Cuando su valor sea 2 será "SPDD_BP_PROY_INV_FILE_FORMULA" formulación del proyecto. 
    */
    IF P_ID_TIPO = 1 THEN 
        open datos_salida for
        SELECT 
            NOMBRE, 
            RUTA_TEMPORAL 
        FROM
            SPDD_BP_PROY_INV_FILE_ARBOL
        WHERE 
          ID_PROY_INVERSION = P_ID_PROY_INVERSION;
    ELSIF P_ID_TIPO = 2 THEN 
        open datos_salida for
        SELECT 
			NOMBRE_ARCHIVO AS NOMBRE,
            RUTA_TEMPORAL 
        FROM 
			SPDD_BP_PROY_INV_FILE_FORMULA
			WHERE 
			ID_PROY_INVERSION = P_ID_PROY_INVERSION;
    END IF;
END;
  GRANT EXECUTE ON "SPDD"."SP_CONSULTA_ARCHIVO_TEMPORAL" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_CONSULTA_ARCHIVO_TEMPORAL" TO "SPDD_CONSULTA"
