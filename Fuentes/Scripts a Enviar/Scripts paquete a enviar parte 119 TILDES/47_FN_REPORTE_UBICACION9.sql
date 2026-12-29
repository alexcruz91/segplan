CREATE OR REPLACE FUNCTION SPDD."FN_REPORTE_UBICACION9" (
P_ID_PLAN_DESARROLLO SPDD_PDD.ID_PLAN_DESARROLLO%type,
P_VIGENCIA spdd_pa_inconsistencia.vigencia%type,
P_CODIGO_ENTIDAD SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD%type, 
P_ID_PROY_INVERSION spdd_pa_inconsistencia.id_proy_inversion%type
)
RETURN INT
AS
V_RETORNO INT:=1;
/*
Modulo: Inconsistencias
Creado por: Andres Morales - SoftManagement S.A
Fecha Creacion: 28/09/2021
Fecha Actualizacion:
Funcion: Consulta y registra  las inconsistencias reporte 9
Nombre: Ubicación de la inversión programada, sin Anualizacion de magnitudes
*/
BEGIN
INSERT INTO spdd_pa_inconsistencia (
SELECT DISTINCT
    0,                                  
    'Ubicación de la inversión',           
    'Anualización',                                  
    0,                                  
    1,                                  
    9,      
    'Ubicación de la inversión con Anualización de magnitudes que no corresponde con el tipo de Anualización',
    (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),
    '',
    SPDD_INFORMACION_PRESUPUESTAL.YEAR,--FLUJO.VIGENCIA,
    PRO.ID_PROY_INVERSION ID_PROY_INVESION,
    1, NULL, NULL 
       FROM 
            SPDD_BP_PROYECTO_INVERSION PRO
            INNER JOIN SPDD_BP_PROY_INV_ESPECIF
            ON SPDD_BP_PROY_INV_ESPECIF.ID_PROY_INVERSION = PRO.ID_PROY_INVERSION
            INNER JOIN SPDD_BP_PROY_INV_META_PLAN
            ON SPDD_BP_PROY_INV_META_PLAN.ID_PROY_OBJ_ESPECIF = SPDD_BP_PROY_INV_ESPECIF.ID_PROY_OBJ_ESPECIF 
            INNER JOIN SPDD_BP_PROY_INV_PRODUCTO
            ON SPDD_BP_PROY_INV_PRODUCTO.ID_PROY_META_PLAN = SPDD_BP_PROY_INV_META_PLAN.ID_PROY_META_PLAN
            INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD
            ON SPDD_BP_PROY_INV_ACTIVIDAD.ID_PRODUCTO = SPDD_BP_PROY_INV_PRODUCTO.ID_PRODUCTO
            INNER JOIN spdd_pa_actividad_asociada
            ON spdd_pa_actividad_asociada.ID_ACTIVIDAD = SPDD_BP_PROY_INV_ACTIVIDAD.ID_ACTIVIDAD
            INNER JOIN spdd_pa_act_ubicacion
            ON spdd_pa_act_ubicacion.ID_PA_ACTIVIDAD = spdd_pa_actividad_asociada.ID_PA_ACTIVIDAD
            INNER JOIN SPDD_INFORMACION_PRESUPUESTAL ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = PRO.CODIGO 
            AND PRO.CODIGO_ENTIDAD = SPDD_INFORMACION_PRESUPUESTAL.CODIGO_DISTRITAL
            AND SPDD_INFORMACION_PRESUPUESTAL.ID_PLAN_DESARROLLO = PRO.ID_PLAN_DESARROLLO 
            INNER JOIN SPDD_REGLA_NEGOCIO_LS REGLA ON spdd_pa_actividad_asociada.ID_LS_ESTADO = REGLA.VALOR AND REGLA.LLAVE = 'PA_ESTADO_ACTIVIDAD_EJECUCION'
     WHERE PRO.ACTUALIZADO = 0
        AND PRO.VERSION = (SELECT MAX(VERSION) FROM SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = PRO.CODIGO 
        AND CODIGO_ENTIDAD = PRO.CODIGO_ENTIDAD AND ACTUALIZADO = 0 AND ID_PLAN_DESARROLLO = PRO.ID_PLAN_DESARROLLO)
        --AND PRO.ID_PROY_INVERSION = 547
        AND (FN_REPORTE_ANUALIZACION9(spdd_pa_actividad_asociada.ID_LS_TIPO_ANUA, PRO.ID_PROY_INVERSION, P_VIGENCIA, SPDD_BP_PROY_INV_ACTIVIDAD.ID_ACTIVIDAD, spdd_pa_act_ubicacion.ID_PA_UBICACION) = 0)
        AND PRO.ID_PROY_INVERSION NOT IN  
        (
        SELECT 
                ID_PROY_INVERSION 
            FROM 
                spdd_pa_inconsistencia 
            WHERE 
                CONSECUTIVO =  9 AND MODULO = 'Ubicación de la inversión' AND VIGENCIA = SPDD_INFORMACION_PRESUPUESTAL.YEAR
                AND ID_LS_ESTADO_INC IN (
                        SELECT 
                            VALOR 
                        FROM 
                            SPDD_REGLA_NEGOCIO_LS 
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
END FN_REPORTE_UBICACION9;
/