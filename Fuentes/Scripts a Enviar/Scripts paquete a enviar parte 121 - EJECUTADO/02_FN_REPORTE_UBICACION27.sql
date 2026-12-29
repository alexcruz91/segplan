CREATE OR REPLACE FUNCTION SPDD."FN_REPORTE_UBICACION27" 
(
P_ID_PLAN_DESARROLLO SPDD_PDD.ID_PLAN_DESARROLLO%type,
P_VIGENCIA spdd_pa_inconsistencia.vigencia%type,
P_CODIGO_ENTIDAD SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD%type, 
P_ID_PROY_INVERSION spdd_pa_inconsistencia.id_proy_inversion%type
)
RETURN INT
AS
/*
Módulo: Inconsistencias
Creado por: Andrés Morales - SoftManagement S.A
Fecha Creación: 28/09/2021
Fecha Actualización:
Función: Consulta y registra  las inconsistencias reporte 27
Nombre: El total de recursos anualizados en las actividades del proyecto es diferente al Flujo financiero de la Ficha EBI
*/
V_RETORNO INT:=1;
BEGIN
  INSERT INTO spdd_pa_inconsistencia (
SELECT DISTINCT
    0,                                  
    'Ubicación de la inversión',           
    'Anualización',                                  
    0,
    1,
    27,
    'El total de recursos anualizados en las actividades del proyecto es diferente al Flujo financiero de la Ficha EBI',
    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),
    '',
    SPDD_INFORMACION_PRESUPUESTAL.YEAR AS VIGENCIA,
    PRO.ID_PROY_INVERSION ID_PROY_INVESION,
    3, NULL, NULL
FROM 
    SPDD_BP_PROYECTO_INVERSION PRO
    INNER JOIN SPDD_INFORMACION_PRESUPUESTAL 
    ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = PRO.CODIGO 
    AND SPDD_INFORMACION_PRESUPUESTAL.CODIGO_DISTRITAL = PRO.CODIGO_ENTIDAD
    AND SPDD_INFORMACION_PRESUPUESTAL.ID_PLAN_DESARROLLO = PRO.ID_PLAN_DESARROLLO 
    WHERE PRO.ACTUALIZADO = 0
    AND PRO.ID_PROY_INVERSION IN (SELECT ID_PROY_INVERSION
		FROM V_REPORTE_INCO_UBICA_INV_27
		WHERE CODIGO_ENTIDAD = SPDD_INFORMACION_PRESUPUESTAL.CODIGO_DISTRITAL
		AND VIGENCIA < P_VIGENCIA)
    AND PRO.VERSION = (SELECT MAX(VERSION) FROM SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = PRO.CODIGO 
    AND CODIGO_ENTIDAD = PRO.CODIGO_ENTIDAD AND ACTUALIZADO = 0 AND ID_PLAN_DESARROLLO = PRO.ID_PLAN_DESARROLLO)
    AND PRO.ID_PROY_INVERSION NOT IN  
        (
        SELECT 
                ID_PROY_INVERSION 
            FROM 
                spdd_pa_inconsistencia 
            WHERE 
                CONSECUTIVO =  27 AND MODULO = 'Ubicación de la inversión' AND VIGENCIA = SPDD_INFORMACION_PRESUPUESTAL.YEAR
                AND ID_LS_ESTADO_INC IN (
                        SELECT 
                            VALOR 
                        FROM 
                            SPDD.SPDD_REGLA_NEGOCIO_LS 
                        WHERE 
                            LLAVE = 'PA_INCONSISTENCIA_CERRADA' OR LLAVE = 'PA_INCONSISTENCIA_SOLICITUD')
            )
AND PRO.id_plan_desarrollo = P_ID_PLAN_DESARROLLO
AND SPDD_INFORMACION_PRESUPUESTAL.YEAR = P_VIGENCIA
AND PRO.CODIGO_ENTIDAD = P_CODIGO_ENTIDAD
AND (PRO.ID_PROY_INVERSION  = P_ID_PROY_INVERSION OR P_ID_PROY_INVERSION = 0)
);
    RETURN V_RETORNO;

 EXCEPTION
 WHEN OTHERS THEN 
    V_RETORNO := 0;
    RETURN V_RETORNO;
END FN_REPORTE_UBICACION27;
/