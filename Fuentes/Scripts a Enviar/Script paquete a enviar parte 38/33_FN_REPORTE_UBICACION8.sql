CREATE OR REPLACE FUNCTION SPDD."FN_REPORTE_UBICACION8" (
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
Función: Consulta y registra  las inconsistencias reporte 8
Nombre: Ubicación de la inversión programada, sin Anualización de magnitudes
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
            8,
            'Ubicación de la inversión programada, sin Anualización de magnitudes',
            (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),
            '',
            SPDD_INFORMACION_PRESUPUESTAL.YEAR,--FLUJO.VIGENCIA,
            PRO.ID_PROY_INVERSION ID_PROY_INVESION,
            1, NULL, NULL 
        FROM
            SPDD_BP_PROYECTO_INVERSION PRO
            INNER JOIN SPDD_PDD
            ON PRO.id_plan_desarrollo =  SPDD_PDD.ID_PLAN_DESARROLLO
            INNER JOIN SPDD_REPORTE_ENTIDAD
            ON SPDD_REPORTE_ENTIDAD.CODIGO_DISTRITAL = PRO.CODIGO_ENTIDAD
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
            LEFT JOIN SPDD_PA_ACT_UBI_DESAGREGA_ANUA
            ON SPDD_PA_ACT_UBI_DESAGREGA_ANUA.ID_PA_UBICACION = spdd_pa_act_ubicacion.ID_PA_UBICACION
            LEFT JOIN SPDD_PA_ACT_UBI_DESAGREGACION
            ON SPDD_PA_ACT_UBI_DESAGREGACION.ID_DESAGREGA = spdd_pa_act_ubi_desagrega_anua.ID_DESAGREGA
            INNER JOIN SPDD_INFORMACION_PRESUPUESTAL ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = PRO.CODIGO
            AND SPDD_INFORMACION_PRESUPUESTAL.CODIGO_DISTRITAL = PRO.CODIGO_ENTIDAD
     WHERE PRO.ACTUALIZADO = 0
        AND PRO.VERSION = (SELECT MAX(VERSION) FROM SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = PRO.CODIGO AND CODIGO_ENTIDAD = PRO.CODIGO_ENTIDAD AND ACTUALIZADO = 0 )
        --AND SPDD_PA_ACT_UBI_DESAGREGACION.MAGNITUD IS NULL
        --AND spdd_pa_act_ubi_desagrega_anua.vig_origen = SPDD_INFORMACION_PRESUPUESTAL.YEAR
        AND spdd_pa_actividad_asociada.ID_LS_TIPO_PROGR <> (SELECT M.VALOR FROM SPDD_REGLA_NEGOCIO_LS M WHERE M.LLAVE = 'TIPO_PROGRAMACION_PA_GESTION_RECURSOS')
        AND spdd_pa_actividad_asociada.ID_LS_ESTADO = (SELECT M.VALOR FROM SPDD_REGLA_NEGOCIO_LS M WHERE M.LLAVE = 'PA_ESTADO_ACTIVIDAD_EJECUCION')
         AND PRO.ID_PROY_INVERSION NOT IN
        (
        SELECT
                ID_PROY_INVERSION
            FROM
                spdd_pa_inconsistencia
            WHERE
                CONSECUTIVO = 8 AND MODULO = 'Ubicación de la inversión' AND VIGENCIA = SPDD_INFORMACION_PRESUPUESTAL.YEAR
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
        AND SPDD_REPORTE_ENTIDAD.CODIGO_DISTRITAL = P_CODIGO_ENTIDAD
        AND (PRO.ID_PROY_INVERSION =  P_ID_PROY_INVERSION OR 0 = P_ID_PROY_INVERSION)
        GROUP BY SPDD_INFORMACION_PRESUPUESTAL.YEAR,PRO.ID_PROY_INVERSION,
        spdd_pa_act_ubicacion.id_pa_ubicacion
        HAVING (NVL(SUM(SPDD_PA_ACT_UBI_DESAGREGACION.MAGNITUD),0) = 0)
);
    RETURN V_RETORNO;
 EXCEPTION
 WHEN OTHERS THEN
    V_RETORNO := 0;
    RETURN V_RETORNO;
END FN_REPORTE_UBICACION8;
/