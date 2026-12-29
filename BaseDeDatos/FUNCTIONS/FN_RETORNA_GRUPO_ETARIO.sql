--------------------------------------------------------
--  DDL for Function FN_RETORNA_GRUPO_ETARIO
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE FUNCTION "SPDD"."FN_RETORNA_GRUPO_ETARIO" 
  (
     P_ID_PROY_INVERSION VARCHAR
  )
   RETURN VARCHAR
AS
    /*
    Módulo: Inconsistencias
    Creado por: Andrés Morales - SoftManagement S.A
    Fecha Creación: 28/09/2021
    Fecha Actualización:
    Función: consulta los grupos etarios asociados a un proyecto para el reporte 14
    Nombre: Ubicación de la inversión con población directa que no ha sido programada
    */
    V_CADENA VARCHAR(1000);
    V_RESULTADO VARCHAR(1000);
    V_REGISTROS INT:=0;
    V_CONTADOR INT:=1;
BEGIN
/*  Se obtine la cantidad de grupos etarios asociados al proyecto inversión, para concatenar mediante la función WHILE  */
     SELECT COUNT(ETARIO.ID_ARGUMENTO) INTO V_REGISTROS FROM 
        SPDD_BP_PROY_INV_POBLACION
         INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE ETARIO 
        ON SPDD_BP_PROY_INV_POBLACION.ID_LS_ETARIO = ETARIO.ID_ARGUMENTO
    WHERE ID_PROY_INVERSION = P_ID_PROY_INVERSION;

/* Se concatenan  todos los grupos etarios en una cadena   */
    WHILE V_CONTADOR <= V_REGISTROS
    LOOP
        SELECT 
            RESULTADO INTO V_CADENA 
        FROM (
             SELECT ROWNUM AS INDICE, ETARIO.RESULTADO FROM 
                SPDD_BP_PROY_INV_POBLACION
                INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE ETARIO 
                    ON SPDD_BP_PROY_INV_POBLACION.ID_LS_ETARIO = ETARIO.ID_ARGUMENTO                
                WHERE ID_PROY_INVERSION = P_ID_PROY_INVERSION 
        ) TABLA1
        WHERE INDICE = V_CONTADOR;

        /* Se valida que el ultimo grupo etario no quede con "-"    */
        IF V_CONTADOR = V_REGISTROS THEN
            V_RESULTADO:=V_RESULTADO||V_CADENA;
        ELSE
            V_RESULTADO:=V_RESULTADO||V_CADENA||' - ';
        END IF;

        V_CONTADOR:=V_CONTADOR+1;
    END LOOP;

   RETURN V_RESULTADO;
END;
  GRANT EXECUTE ON "SPDD"."FN_RETORNA_GRUPO_ETARIO" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."FN_RETORNA_GRUPO_ETARIO" TO "SPDD_CONSULTA"
