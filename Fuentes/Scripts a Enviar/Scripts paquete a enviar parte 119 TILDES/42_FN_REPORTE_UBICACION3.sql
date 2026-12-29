CREATE OR REPLACE FUNCTION SPDD."FN_REPORTE_UBICACION3" (
     P_ID_PLAN_DESARROLLO SPDD_PDD.ID_PLAN_DESARROLLO%type,
    P_VIGENCIA spdd_pa_inconsistencia.vigencia%type,
    P_CODIGO_ENTIDAD SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD%type, 
    P_ID_PROY_INVERSION spdd_pa_inconsistencia.id_proy_inversion%type
)
RETURN INT
AS
/*
Modulo: Inconsistencias
Creado por: Andres Morales - SoftManagement S.A
Fecha Creacion: 28/09/2021
Fecha Actualizacion:
Funcion: Consulta y registra  las inconsistencias reporte 3
Nombre: Actividades del proyecto sin Ubicacion de la inversion
*/
V_RETORNO INT:=1;
BEGIN
  INSERT INTO spdd_pa_inconsistencia (
       SELECT DISTINCT
            0,
            'Ubicación de la inversión',           
            'Anualizacion',                                
            0,
            1,
            3,
            'Actividades del proyecto sin Ubicación de la inversión',
            (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),
            '',
            SPDD_INFORMACION_PRESUPUESTAL.YEAR,--FLUJO.VIGENCIA,
            PROY.ID_PROY_INVERSION ID_PROY_INVESION,
            1, NULL, NULL 
FROM 
    spdd_pa_actividad_asociada actasc
    join spdd_bp_proy_inv_actividad on spdd_bp_proy_inv_actividad.id_actividad = actasc.id_actividad
    join spdd_bp_proy_inv_producto prod on prod.id_producto = spdd_bp_proy_inv_actividad.id_producto
    join spdd_bp_proy_inv_meta_plan meta on meta.id_proy_meta_plan = prod.id_proy_meta_plan
    join spdd_bp_proy_inv_especif obj on obj.id_proy_obj_especif = meta.id_proy_obj_especif
    join spdd_bp_proyecto_inversion proy on proy.id_proy_inversion = obj.id_proy_inversion
    INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE
    ON SPDD_BP_PROY_INV_ACTIVIDAD.ID_LS_UNIDAD_MEDIDA = SPDD_ARGUMENTO_LISTA_SIMPLE.ID_ARGUMENTO
    INNER JOIN SPDD_PDD
    ON PROY.id_plan_desarrollo =  SPDD_PDD.ID_PLAN_DESARROLLO
    INNER JOIN SPDD_REPORTE_ENTIDAD
    ON SPDD_REPORTE_ENTIDAD.CODIGO_DISTRITAL = PROY.CODIGO_ENTIDAD
    INNER JOIN SPDD_INFORMACION_PRESUPUESTAL ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = PROY.CODIGO
    AND SPDD_INFORMACION_PRESUPUESTAL.ID_PLAN_DESARROLLO = PROY.ID_PLAN_DESARROLLO    
WHERE
    actasc.id_pa_actividad not in (select ubi.id_pa_actividad from spdd_pa_act_ubicacion ubi)
    AND actasc.ID_LS_ESTADO = (SELECT W.VALOR FROM SPDD_REGLA_NEGOCIO_LS W WHERE W.LLAVE = 'PA_ESTADO_ACTIVIDAD_EJECUCION')
    AND PROY.ACTUALIZADO = 0
    AND PROY.VERSION = (SELECT MAX(VERSION) FROM SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = PROY.CODIGO 
    AND CODIGO_ENTIDAD = PROY.CODIGO_ENTIDAD AND ACTUALIZADO = 0 AND ID_PLAN_DESARROLLO = PROY.ID_PLAN_DESARROLLO)
    AND PROY.ID_PROY_INVERSION NOT IN  
        (
        SELECT 
                ID_PROY_INVERSION 
            FROM 
                spdd_pa_inconsistencia 
            WHERE 
                CONSECUTIVO = 3 AND MODULO = 'Ubicación de la inversión' AND VIGENCIA = SPDD_INFORMACION_PRESUPUESTAL.YEAR
                AND ID_LS_ESTADO_INC IN (
                        SELECT 
                            VALOR 
                        FROM 
                            SPDD.SPDD_REGLA_NEGOCIO_LS 
                        WHERE 
                            LLAVE = 'PA_INCONSISTENCIA_CERRADA' OR LLAVE = 'PA_INCONSISTENCIA_SOLICITUD')
    )
    AND proy.id_plan_desarrollo = P_ID_PLAN_DESARROLLO
        AND SPDD_INFORMACION_PRESUPUESTAL.YEAR = P_VIGENCIA
        AND PROY.CODIGO_ENTIDAD = P_CODIGO_ENTIDAD
        AND (proy.ID_PROY_INVERSION =  P_ID_PROY_INVERSION OR P_ID_PROY_INVERSION = 0)
);
    RETURN V_RETORNO;
 EXCEPTION
 WHEN OTHERS THEN 
    V_RETORNO := 0;
    RETURN V_RETORNO;
END FN_REPORTE_UBICACION3;
/