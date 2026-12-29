CREATE OR REPLACE FUNCTION SPDD.FN_REPORTE_UBICACION_SEGCU1361(P_IDPLANIFICACION NUMBER)
RETURN INT
AS

/*
@Author Jose Estevez
@Version 1.0 22/10/2021
@Version 1.1 02/10/2021 se ajustan los join
@Version 1.2 17/11/2021 se cambia tabla por SPDD_ENTIDAD
@Version 1.3 29/11/2021 se ajusta condicion
@Version 1.4 01/12/2021 se agregan joins
@Version 1.4 02/12/2021 se ajusta condición para que se genere inconsistencias
@Version 1.5 15/12/2021 se ajusta versión 1.4 modificando condicion
@Version 1.6 30/12/2021 se adiciona condición para que no genere inconsistencia si el tipo de seguimiento es INDICADORES
*/

V_RETORNO INT:=1;
V_PLANIFICACIONVALIDA NUMBER:=0;
BEGIN
IF P_IDPLANIFICACION IS NULL THEN
	INSERT INTO SPDD_PA_SEG_INCONSISTENCIA (
        SELECT DISTINCT
            0,
            'Ubicación de la inversión',
            'Magnitud y Recursos',
            1,
            0,
            1,
            'Actividades del proyecto sin reporte de magnitud y/o recursos y sin observaciones ',
            (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),
            '',
            SPDD_INFORMACION_PRESUPUESTAL.YEAR,--FLUJO.VIGENCIA,
            PRO.ID_PROY_INVERSION ID_PROY_INVESION,
            null,
            PRO.CODIGO_ENTIDAD
        FROM
            SPDD_PARAMETRO_GENERAL parametroAnioVigente,
            SPDD_BP_PROYECTO_INVERSION PRO
            INNER JOIN SPDD_PDD
            ON PRO.id_plan_desarrollo =  SPDD_PDD.ID_PLAN_DESARROLLO
            INNER JOIN SPDD_INFORMACION_PRESUPUESTAL ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = PRO.CODIGO
            AND SPDD_INFORMACION_PRESUPUESTAL.CODIGO_DISTRITAL = PRO.CODIGO_ENTIDAD
            INNER JOIN SPDD_ENTIDAD
            ON SPDD_ENTIDAD.CODIGO_ENTIDAD = PRO.CODIGO_ENTIDAD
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
            INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE
            ON SPDD_BP_PROY_INV_ACTIVIDAD.ID_LS_UNIDAD_MEDIDA = SPDD_ARGUMENTO_LISTA_SIMPLE.ID_ARGUMENTO
            INNER JOIN spdd_pa_act_ubicacion
            ON spdd_pa_act_ubicacion.ID_PA_ACTIVIDAD = spdd_pa_actividad_asociada.ID_PA_ACTIVIDAD
            INNER JOIN SPDD_PA_ACT_UBI_DESAG_ANUA_SEG anua
            ON anua.ID_PA_UBICACION = spdd_pa_act_ubicacion.ID_PA_UBICACION
            INNER JOIN SPDD_PA_ACT_UBI_DESAGREGAC_SEG desag
            ON desag.ID_DESAGREGA = anua.ID_DESAGREGA

            --INNER JOIN SPDD_PA_INCONSISTENCIA  ON SPDD_PA_INCONSISTENCIA.ID_PROY_INVERSION = PRO.ID_PROY_INVERSION
        WHERE
            PRO.ACTUALIZADO = 0
            AND PRO.VERSION = (SELECT MAX(VERSION) FROM SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = PRO.CODIGO AND CODIGO_ENTIDAD = PRO.CODIGO_ENTIDAD AND ACTUALIZADO = 0)
            AND spdd_pa_actividad_asociada.ID_LS_TIPO_PROGR <> (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS srnl WHERE LLAVE = 'PA_PROGRAMADO_VIGENCIA_POSTERIOR')
            AND spdd_pa_actividad_asociada.ID_LS_ESTADO = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_ESTADO_ACTIVIDAD_EJECUCION')
            AND parametroAnioVigente.NOMBRE='ANIO_VIGENTE'
            AND desag.VIGENCIA = parametroAnioVigente.ARGUMENTO
            AND anua.VIG_ORIGEN = parametroAnioVigente.ARGUMENTO
            AND anua.VIGENCIA = parametroAnioVigente.ARGUMENTO
            AND (SPDD_PA_ACT_UBICACION.ID_PA_UBICACION IN (
                    SELECT SEGMAG.ID_PA_UBICACION
                    FROM SPDD_PA_ACT_UBI_SEG_MAG SEGMAG
                             INNER JOIN SPDD_PA_ACT_UBI_SEG_MAG_VIG SEGMAGVIG ON SEGMAG.ID_UBI_SEG = SEGMAGVIG.ID_UBI_SEG
                    WHERE SEGMAGVIG.VIGENCIA = SPDD_INFORMACION_PRESUPUESTAL.YEAR
                     AND CASE WHEN 
                     	(SEGMAGVIG.MAGNITUD_CONT IS NOT NULL OR SEGMAGVIG.MAGNITUD_ENT IS NOT NULL
                     	OR SEGMAG.MAGNITUD_CONT IS NOT NULL)
                     	AND (SEGMAGVIG.RECURSOS IS NOT NULL OR SEGMAG.COMPROMISO IS NOT NULL) THEN 0
                     	WHEN
                     	((SEGMAGVIG.MAGNITUD_CONT IS NULL or SEGMAGVIG.MAGNITUD_ENT IS NULL
                     	or SEGMAG.MAGNITUD_CONT IS NULL) AND (SEGMAGVIG.RECURSOS IS NULL or SEGMAG.COMPROMISO IS NULL))
                     	AND SEGMAG.OBSERVACION IS NOT NULL THEN 0
                     	ELSE 1
                     	END = 1

                )OR (
                    SPDD_PA_ACT_UBICACION.ID_PA_UBICACION NOT IN (
                       SELECT SEGMAG.ID_PA_UBICACION
                    FROM SPDD_PA_ACT_UBI_SEG_MAG SEGMAG
                    )
                )
            )
            AND PRO.ID_PROY_INVERSION NOT IN
            (
            SELECT
                    ID_PROY_INVERSION
                FROM
                    SPDD_PA_SEG_INCONSISTENCIA
                WHERE
                    CONSECUTIVO =  1 AND MODULO = 'Ubicación de la inversión' AND VIGENCIA = SPDD_INFORMACION_PRESUPUESTAL.YEAR
                    AND DESCRIPCION = 'Actividades del proyecto sin reporte de magnitud y/o recursos y sin observaciones '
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
            SPDD_INFORMACION_PRESUPUESTAL.APROPIACION_DEFINITIVA,
            SPDD_INFORMACION_PRESUPUESTAL.YEAR,--FLUJO.VIGENCIA,
            PRO.ID_PROY_INVERSION,
            PRO.CODIGO_ENTIDAD);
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
            'Magnitud y Recursos',
            1,
            0,
            1,
            'Actividades del proyecto sin reporte de magnitud y/o recursos y sin observaciones ',
            (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),
            '',
            SPDD_INFORMACION_PRESUPUESTAL.YEAR,--FLUJO.VIGENCIA,
            PRO.ID_PROY_INVERSION ID_PROY_INVESION,
            null,
            PRO.CODIGO_ENTIDAD
        FROM
            SPDD_PARAMETRO_GENERAL parametroAnioVigente,
            SPDD_BP_PROYECTO_INVERSION PRO
            INNER JOIN SPDD_PDD
            ON PRO.id_plan_desarrollo =  SPDD_PDD.ID_PLAN_DESARROLLO
            INNER JOIN SPDD_INFORMACION_PRESUPUESTAL ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = PRO.CODIGO
            AND SPDD_INFORMACION_PRESUPUESTAL.CODIGO_DISTRITAL = PRO.CODIGO_ENTIDAD
            INNER JOIN SPDD_ENTIDAD
            ON SPDD_ENTIDAD.CODIGO_ENTIDAD = PRO.CODIGO_ENTIDAD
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
            INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE
            ON SPDD_BP_PROY_INV_ACTIVIDAD.ID_LS_UNIDAD_MEDIDA = SPDD_ARGUMENTO_LISTA_SIMPLE.ID_ARGUMENTO
            INNER JOIN spdd_pa_act_ubicacion
            ON spdd_pa_act_ubicacion.ID_PA_ACTIVIDAD = spdd_pa_actividad_asociada.ID_PA_ACTIVIDAD
            INNER JOIN SPDD_PA_ACT_UBI_DESAG_ANUA_SEG anua
            ON anua.ID_PA_UBICACION = spdd_pa_act_ubicacion.ID_PA_UBICACION
            INNER JOIN SPDD_PA_ACT_UBI_DESAGREGAC_SEG desag
            ON desag.ID_DESAGREGA = anua.ID_DESAGREGA

            --INNER JOIN SPDD_PA_INCONSISTENCIA  ON SPDD_PA_INCONSISTENCIA.ID_PROY_INVERSION = PRO.ID_PROY_INVERSION
        WHERE
            PRO.ACTUALIZADO = 0
            AND PRO.VERSION = (SELECT MAX(VERSION) FROM SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = PRO.CODIGO AND CODIGO_ENTIDAD = PRO.CODIGO_ENTIDAD AND ACTUALIZADO = 0)
            AND spdd_pa_actividad_asociada.ID_LS_TIPO_PROGR <> (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS srnl WHERE LLAVE = 'PA_PROGRAMADO_VIGENCIA_POSTERIOR')
            AND parametroAnioVigente.NOMBRE='ANIO_VIGENTE'
            AND desag.VIGENCIA = parametroAnioVigente.ARGUMENTO
            AND anua.VIG_ORIGEN = parametroAnioVigente.ARGUMENTO
            AND anua.VIGENCIA = parametroAnioVigente.ARGUMENTO
            AND (SPDD_PA_ACT_UBICACION.ID_PA_UBICACION IN (
                    SELECT SEGMAG.ID_PA_UBICACION
                    FROM SPDD_PA_ACT_UBI_SEG_MAG SEGMAG
                             INNER JOIN SPDD_PA_ACT_UBI_SEG_MAG_VIG SEGMAGVIG ON SEGMAG.ID_UBI_SEG = SEGMAGVIG.ID_UBI_SEG
                    WHERE SEGMAGVIG.VIGENCIA = SPDD_INFORMACION_PRESUPUESTAL.YEAR
                     AND CASE WHEN 
                     	(SEGMAGVIG.MAGNITUD_CONT IS NOT NULL OR SEGMAGVIG.MAGNITUD_ENT IS NOT NULL
                     	OR SEGMAG.MAGNITUD_CONT IS NOT NULL)
                     	AND (SEGMAGVIG.RECURSOS IS NOT NULL OR SEGMAG.COMPROMISO IS NOT NULL) THEN 0
                     	WHEN
                     	((SEGMAGVIG.MAGNITUD_CONT IS NULL or SEGMAGVIG.MAGNITUD_ENT IS NULL
                     	or SEGMAG.MAGNITUD_CONT IS NULL) AND (SEGMAGVIG.RECURSOS IS NULL or SEGMAG.COMPROMISO IS NULL))
                     	AND SEGMAG.OBSERVACION IS NOT NULL THEN 0
                     	ELSE 1
                     	END = 1

                )OR (
                    SPDD_PA_ACT_UBICACION.ID_PA_UBICACION NOT IN (
                       SELECT SEGMAG.ID_PA_UBICACION
                    FROM SPDD_PA_ACT_UBI_SEG_MAG SEGMAG
                    )
                )
            )
            AND PRO.ID_PROY_INVERSION NOT IN
            (
            SELECT
                    ID_PROY_INVERSION
                FROM
                    SPDD_PA_SEG_INCONSISTENCIA
                WHERE
                    CONSECUTIVO =  1 AND MODULO = 'Ubicación de la inversión' AND VIGENCIA = SPDD_INFORMACION_PRESUPUESTAL.YEAR
                    AND DESCRIPCION = 'Actividades del proyecto sin reporte de magnitud y/o recursos y sin observaciones '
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
            SPDD_INFORMACION_PRESUPUESTAL.APROPIACION_DEFINITIVA,
            SPDD_INFORMACION_PRESUPUESTAL.YEAR,--FLUJO.VIGENCIA,
            PRO.ID_PROY_INVERSION,
            PRO.CODIGO_ENTIDAD);
	    RETURN V_RETORNO;
	ELSE
		RETURN V_RETORNO;
	END IF;
END IF;

 EXCEPTION
 WHEN OTHERS THEN
    V_RETORNO := 0;
    RETURN V_RETORNO;
END FN_REPORTE_UBICACION_SEGCU1361;
/