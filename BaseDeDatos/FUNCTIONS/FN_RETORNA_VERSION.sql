--------------------------------------------------------
--  DDL for Function FN_RETORNA_VERSION
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE FUNCTION "SPDD"."FN_RETORNA_VERSION" 
  (
     P_VIGENCIA INT
    ,P_ID_PLAN_DESARROLLO INT
    ,P_CODIGO_ENTIDAD INT
  )
   RETURN VARCHAR
AS
/***************************************************************************
Modulo: Inconsistencias
Creado por: Andres Morales - SoftManagement S.A
Fecha Creacion: 28/09/2021
Fecha Actualizacion:
Funcion: Retorna la version / etapa en la que se encuentra el sistema
****************************************************************************/
    V_RESULTADO VARCHAR(32);
BEGIN
   SELECT 
        MAX(AR_PROCESO.RESULTADO) INTO  V_RESULTADO
    FROM 
        SPDD_PA_AFS_PLANIFICACION PLANIFICACION
        INNER JOIN SPDD_PA_AFS_PLAN_APERTURA APERTURA
            ON (PLANIFICACION.ID_PLANIFICACION = APERTURA.ID_PLANIFICACION)
        INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE AR_PROCESO
            ON (AR_PROCESO.ID_ARGUMENTO = PLANIFICACION.ID_LS_PROCESO)
    WHERE 
        --PLANIFICACION.VIGENCIA = P_VIGENCIA
        PLANIFICACION.ID_PLAN_DESARROLLO = P_ID_PLAN_DESARROLLO
        AND APERTURA.CODIGO_ENTIDAD = P_CODIGO_ENTIDAD
        AND TO_DATE(TO_CHAR(PLANIFICACION.FECHA_FINAL_SDP,'DD/MM/YYYY'),'DD/MM/YYYY') >= TO_DATE(TO_CHAR(CURRENT_DATE,'DD/MM/YYYY'),'DD/MM/YYYY')
        AND APERTURA.estado <> 0
        AND RESULTADO IN ('Actualización','Programación','Reprogramación')
        AND ROWNUM = 1;
   RETURN V_RESULTADO;
END;
  GRANT EXECUTE ON "SPDD"."FN_RETORNA_VERSION" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."FN_RETORNA_VERSION" TO "SPDD_CONSULTA"
