CREATE OR REPLACE FUNCTION SPDD."FN_REPORTE_UBICACION25" 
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
Función: Consulta y registra  las inconsistencias reporte 25
Nombre: Valor del flujo financiero de Ficha EBI diferente a lo programado en el plan de acción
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
    25,
    'Valor del flujo financiero de Ficha EBI diferente a lo programado en el plan de acción',
    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),
    '',
    SPDD_BP_PROY_INV_FLUJO.VIGENCIA,
    PRO.ID_PROY_INVERSION ID_PROY_INVESION,
    3, NULL, NULL
FROM 
    SPDD_BP_PROYECTO_INVERSION PRO
    INNER JOIN SPDD_INFORMACION_PRESUPUESTAL 
    ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = PRO.CODIGO
    AND SPDD_INFORMACION_PRESUPUESTAL.CODIGO_DISTRITAL = PRO.CODIGO_ENTIDAD
    INNER JOIN SPDD_BP_PROY_INV_COMPONENTE
    ON spdd_bp_proy_inv_componente.id_proy_inversion = PRO.ID_PROY_INVERSION
    INNER JOIN SPDD_BP_PROY_INV_FLUJO
    ON SPDD_BP_PROY_INV_FLUJO.ID_COMPONENTE_INV = SPDD_BP_PROY_INV_COMPONENTE.ID_COMPONENTE_INV
    WHERE PRO.ACTUALIZADO = 0
    ---AND PRO.ID_PROY_INVERSION = 1615
    AND PRO.VERSION = (SELECT MAX(VERSION) FROM SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = PRO.CODIGO AND CODIGO_ENTIDAD = PRO.CODIGO_ENTIDAD AND ACTUALIZADO = 0 )
    AND PRO.ID_PROY_INVERSION IN (SELECT M.ID_PROY_INVERSION FROM V_REPORTE_INCO_UBICA_INV_25 M WHERE VIGENCIA = (SELECT ARGUMENTO FROM SPDD_PARAMETRO_GENERAl WHERE NOMBRE = 'ANIO_VIGENTE'))
    AND PRO.ID_PROY_INVERSION NOT IN  
        (
        SELECT 
                ID_PROY_INVERSION 
            FROM 
                spdd_pa_inconsistencia 
            WHERE 
                CONSECUTIVO =  25 AND MODULO = 'Ubicación de la inversión' AND VIGENCIA = SPDD_INFORMACION_PRESUPUESTAL.YEAR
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
END FN_REPORTE_UBICACION25;
/