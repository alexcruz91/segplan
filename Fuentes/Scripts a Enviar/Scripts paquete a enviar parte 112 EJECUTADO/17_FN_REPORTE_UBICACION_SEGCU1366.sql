CREATE OR REPLACE FUNCTION SPDD.FN_REPORTE_UBICACION_SEGCU1366(P_IDPLANIFICACION NUMBER)
RETURN INT
AS
V_RETORNO INT:=1;
V_PLANIFICACIONVALIDA NUMBER:=0;
/*
@Author Jose Estevez
@Version 1
@Version 1.1 Se ajusta join con tabla SPDD_PA_CRP_ACTIVIDAD_SEG
@Version 1.2 29/11/2021 se ajusta join crp
@Version 1.3 6/12/2021 se ajuste join informacion presupuestal
@Version 1.4 30/12/2021 se adiciona condición para que no genere inconsistencia si el tipo de seguimiento es INDICADORES
*/
BEGIN
IF P_IDPLANIFICACION IS NULL THEN
	INSERT INTO SPDD_PA_SEG_INCONSISTENCIA (
        SELECT DISTINCT
            0,
            'Ubicación de la inversión',
            'Asociar CRP',
            0,
            1,
            2,
            ' La suma total de los Crps asociados a las actividades del proyecto es inferior al total del valor del proyecto tanto para valor neto (Compromisos) como para giros. ',
            (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),
            '',
            sip.YEAR,--FLUJO.VIGENCIA,
            PRO.ID_PROY_INVERSION ID_PROY_INVESION,
            null,
            PRO.CODIGO_ENTIDAD
        FROM
            SPDD_BP_PROYECTO_INVERSION PRO
            INNER JOIN SPDD_PDD
            ON PRO.id_plan_desarrollo =  SPDD_PDD.ID_PLAN_DESARROLLO
            INNER JOIN (
             SELECT distinct ID_PLAN_DESARROLLO,CODIGO_DISTRITAL,CODIGO_PROYECTO, sum(EJECUCION_VIGENCIA) recVigencia, YEAR,  SUM(GIROS_VIGENCIA) girosVigencia FROM SPDD_INFORMACION_PRESUPUESTAL
             group by ID_PLAN_DESARROLLO,CODIGO_DISTRITAL,CODIGO_PROYECTO,YEAR
             ) sip on sip.CODIGO_PROYECTO=PRO.CODIGO and sip.CODIGO_DISTRITAL = PRO.CODIGO_ENTIDAD
             AND SIP.ID_PLAN_DESARROLLO = PRO.ID_PLAN_DESARROLLO
            INNER JOIN SPDD_ENTIDAD
            ON SPDD_ENTIDAD.CODIGO_ENTIDAD = PRO.CODIGO_ENTIDAD
            INNER JOIN SPDD_PA_CRP
            ON PRO.CODIGO = SPDD_PA_CRP.CODPROYECTO AND PRO.CODIGO_ENTIDAD = SPDD_PA_CRP.CODIGO_ENTIDAD
            INNER JOIN SPDD_PA_CRP_ACTIVIDAD_SEG
            ON SPDD_PA_CRP.ID_CRP = SPDD_PA_CRP_ACTIVIDAD_SEG.ID_CRP
            INNER JOIN spdd_pa_actividad_asociada ON spdd_pa_actividad_asociada.ID_PA_ACTIVIDAD = SPDD_PA_CRP_ACTIVIDAD_SEG.ID_PA_ACTIVIDAD 
        WHERE
            PRO.ACTUALIZADO = 0
            AND spdd_pa_actividad_asociada.ID_LS_ESTADO = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_ESTADO_ACTIVIDAD_EJECUCION')
            AND PRO.VERSION = (SELECT MAX(VERSION) FROM SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = PRO.CODIGO 
            AND CODIGO_ENTIDAD = PRO.CODIGO_ENTIDAD AND ACTUALIZADO = 0 AND ID_PLAN_DESARROLLO = PRO.ID_PLAN_DESARROLLO)
            AND SPDD_PA_CRP.VIGENCIA =sip.YEAR
            AND PRO.ID_PROY_INVERSION NOT IN
            (
            SELECT
                    ID_PROY_INVERSION
                FROM
                    SPDD_PA_SEG_INCONSISTENCIA
                WHERE
                    CONSECUTIVO =  2 AND MODULO = 'Ubicación de la inversión' AND VIGENCIA = sip.YEAR
                    AND ID_LS_ESTADO IN (
                            SELECT
                                VALOR
                            FROM
                                SPDD_REGLA_NEGOCIO_LS
                            WHERE
                                LLAVE = 'PA_INCONSISTENCIA_CERRADA' OR LLAVE = 'PA_INCONSISTENCIA_SOLICITUD')
            )
        GROUP BY
        --    SPDD_PA_ACT_UBI_DESAGREGACION.RECURSOS,
            sip.recVigencia,
            sip.girosVigencia,
            sip.YEAR,--FLUJO.VIGENCIA,
            PRO.ID_PROY_INVERSION,
            PRO.CODIGO_ENTIDAD
        HAVING
         (SUM(NVL(SPDD_PA_CRP_ACTIVIDAD_SEG.COMPROMISOS, 0)) < sip.recVigencia)
         OR (SUM(NVL(SPDD_PA_CRP_ACTIVIDAD_SEG.GIROS, 0)) < sip.girosVigencia));
    RETURN V_RETORNO;
ELSE
	SELECT NVL(plan.ID_PLANIFICACION,0) INTO V_PLANIFICACIONVALIDA FROM SPDD_PA_AFS_PLANIFICACION plan 
	WHERE plan.ID_PLANIFICACION = P_IDPLANIFICACION 
	AND (plan.ID_LS_TIPO_SEGUIMIENTO IS NULL OR plan.ID_LS_TIPO_SEGUIMIENTO <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE='TIPO_SEGUIMIENTO_INDICADORES'));

	IF V_PLANIFICACIONVALIDA <> 0 THEN
		INSERT INTO SPDD_PA_SEG_INCONSISTENCIA (
        SELECT DISTINCT
            0,
            'Ubicación de la inversión',
            'Asociar CRP',
            0,
            1,
            2,
            ' La suma total de los Crps asociados a las actividades del proyecto es inferior al total del valor del proyecto tanto para valor neto (Compromisos) como para giros. ',
            (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),
            '',
            sip.YEAR,--FLUJO.VIGENCIA,
            PRO.ID_PROY_INVERSION ID_PROY_INVESION,
            null,
            PRO.CODIGO_ENTIDAD
        FROM
            SPDD_BP_PROYECTO_INVERSION PRO
            INNER JOIN SPDD_PDD
            ON PRO.id_plan_desarrollo =  SPDD_PDD.ID_PLAN_DESARROLLO
            INNER JOIN (
             SELECT distinct ID_PLAN_DESARROLLO,CODIGO_DISTRITAL,CODIGO_PROYECTO, sum(EJECUCION_VIGENCIA) recVigencia, YEAR,  SUM(GIROS_VIGENCIA) girosVigencia FROM SPDD_INFORMACION_PRESUPUESTAL
             group by ID_PLAN_DESARROLLO,CODIGO_DISTRITAL,CODIGO_PROYECTO,YEAR
             ) sip on sip.CODIGO_PROYECTO=PRO.CODIGO and sip.CODIGO_DISTRITAL = PRO.CODIGO_ENTIDAD
             AND SIP.ID_PLAN_DESARROLLO = PRO.ID_PLAN_DESARROLLO
            INNER JOIN SPDD_ENTIDAD
            ON SPDD_ENTIDAD.CODIGO_ENTIDAD = PRO.CODIGO_ENTIDAD
            INNER JOIN SPDD_PA_CRP
            ON PRO.CODIGO = SPDD_PA_CRP.CODPROYECTO AND PRO.CODIGO_ENTIDAD = SPDD_PA_CRP.CODIGO_ENTIDAD
            INNER JOIN SPDD_PA_CRP_ACTIVIDAD_SEG
            ON SPDD_PA_CRP.ID_CRP = SPDD_PA_CRP_ACTIVIDAD_SEG.ID_CRP
        WHERE
            PRO.ACTUALIZADO = 0
            AND PRO.VERSION = (SELECT MAX(VERSION) FROM SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = PRO.CODIGO 
            AND CODIGO_ENTIDAD = PRO.CODIGO_ENTIDAD AND ACTUALIZADO = 0 AND ID_PLAN_DESARROLLO = PRO.ID_PLAN_DESARROLLO)
            AND SPDD_PA_CRP.VIGENCIA =sip.YEAR
            AND PRO.ID_PROY_INVERSION NOT IN
            (
            SELECT
                    ID_PROY_INVERSION
                FROM
                    SPDD_PA_SEG_INCONSISTENCIA
                WHERE
                    CONSECUTIVO =  2 AND MODULO = 'Ubicación de la inversión' AND VIGENCIA = sip.YEAR
                    AND ID_LS_ESTADO IN (
                            SELECT
                                VALOR
                            FROM
                                SPDD_REGLA_NEGOCIO_LS
                            WHERE
                                LLAVE = 'PA_INCONSISTENCIA_CERRADA' OR LLAVE = 'PA_INCONSISTENCIA_SOLICITUD')
            )
        GROUP BY
        --    SPDD_PA_ACT_UBI_DESAGREGACION.RECURSOS,
            sip.recVigencia,
            sip.girosVigencia,
            sip.YEAR,--FLUJO.VIGENCIA,
            PRO.ID_PROY_INVERSION,
            PRO.CODIGO_ENTIDAD
        HAVING
         (SUM(NVL(SPDD_PA_CRP_ACTIVIDAD_SEG.COMPROMISOS, 0)) < sip.recVigencia)
         OR (SUM(NVL(SPDD_PA_CRP_ACTIVIDAD_SEG.GIROS, 0)) < sip.girosVigencia));
	    RETURN V_RETORNO;
	ELSE
		RETURN V_RETORNO;
	END IF;
END IF;
 EXCEPTION
 WHEN OTHERS THEN
    V_RETORNO := 0;
    RETURN V_RETORNO;
END FN_REPORTE_UBICACION_SEGCU1366;
/