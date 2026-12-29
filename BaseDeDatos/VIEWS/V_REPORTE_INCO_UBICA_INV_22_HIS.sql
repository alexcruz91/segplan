--------------------------------------------------------
--  DDL for View V_REPORTE_INCO_UBICA_INV_22_HIS
--------------------------------------------------------

  CREATE OR REPLACE FORCE EDITIONABLE VIEW "SPDD"."V_REPORTE_INCO_UBICA_INV_22_HIS" ("NOMBRE_ACTIVIDAD", "PLAN_DESARROLLO", "ID_PLAN_DESARROLLO", "ENTIDAD", "CODIGO_ENTIDAD", "VIGENCIA", "ID_PROY_INVERSION", "PROYECTO_INVERSION", "VERSION", "CODIGO_ACTIVIDAD", "CONSECUTIVO", "SISTEMA", "VERSION_REPORTE", "DIRECCION", "NOMBRE", "COORDENADAS", "LOCALIDAD", "UPZ", "UPR", "BARRIO", "VEREDA", "DEP_MUNI", "TOTAL", "PLAN_APERTURA_ANTERIOR") AS SELECT DISTINCT
/*
Modulo: Inconsistencias
Creado por: Andres Morales - SoftManagement S.A
Fecha Creacion: 28/09/2021
Fecha Modificacion : 1. 16/02/2026
                     2.
                     3. 
Autor Modificacion : 1. Leonardo Cruz
                     2. 
                     3. 
Objeto Modificacion: 1. RQ-304-2025: Aplicar inconsistencia solo a actividades en estado EJECUCIÓN.
                     2. 
                     3. 
Funcion: Consulta y registra  las inconsistencias reporte 22
Nombre: Objeto geografico duplicado en la misma actividad del proyecto de inversión
*/

        TABLA.NOMBRE_ACTIVIDAD,
        TABLA.NOMBRE_PLAN AS PLAN_DESARROLLO,
        TABLA.ID_PLAN_DESARROLLO,
        TABLA.CODIGO_ENTIDAD || ' - ' || TABLA.ENTIDAD AS ENTIDAD,
        TABLA.CODIGO_ENTIDAD,
        TABLA.VIGENCIA,
        TABLA.ID_PROY_INVERSION,
        TABLA.COD_PROYECTO || ' - ' || TABLA.NOMBRE_PROYECTO AS PROYECTO_INVERSION,
        TABLA.VERSION,
        TABLA.ID_ACTIVIDAD AS CODIGO_ACTIVIDAD,
        TABLA.CONSECUTIVO,
        (SELECT ARGUMENTO FROM SPDD_PARAMETRO_GENERAL WHERE NOMBRE = 'NOMBRE_SISTEMA' AND ROWNUM = 1) AS SISTEMA,
        NVL(FN_RETORNA_VERSION(TABLA.VIGENCIA, TABLA.ID_PLAN_DESARROLLO, TABLA.CODIGO_ENTIDAD), 'N/A') AS VERSION_REPORTE,
        UB.DIRECCION,
        UB.DENOMINACION AS NOMBRE,
        NVL(VISTA.COORDENADAS,'N/A') AS COORDENADAS,
        NVL(TABLA.LOCALIDAD,'N/A') AS LOCALIDAD,
        NVL(TABLA.UPZ,'N/A') AS UPZ,
        NVL(TABLA.UPR,'N/A') AS UPR,
        NVL(TABLA.BARRIO,'N/A') AS BARRIO,
        NVL(TABLA.VEREDA,'N/A') AS VEREDA,
        NVL(TABLA.DEP_MUNI,'N/A') AS DEP_MUNI,
        TABLA.NUMERO_REGISTROS AS TOTAL,
		UB.VERSION AS PLAN_APERTURA_ANTERIOR
    FROM 
    (SELECT
        PROY.id_plan_desarrollo, PROY.CODIGO_ENTIDAD,
        SPDD_BP_PROY_INV_ACTIVIDAD.CONSECUTIVO || '-' || SPDD_BP_PROY_INV_ACTIVIDAD.PROCESO || ' ' || SPDD_BP_PROY_INV_ACTIVIDAD.MAGNITUD || ' ' || SPDD_ARGUMENTO_LISTA_SIMPLE.RESULTADO || ' ' || SPDD_BP_PROY_INV_ACTIVIDAD.DESCRIPCION || ' - ' || 'Poblacion (' || TIPO_POBLACION.RESULTADO || ')' AS NOMBRE_ACTIVIDAD,
        SPDD_PDD.NOMBRE_PLAN,
        SPDD_REPORTE_ENTIDAD.NOMBRE AS ENTIDAD,
        SPDD_INFORMACION_PRESUPUESTAL.YEAR AS VIGENCIA,
        PROY.ID_PROY_INVERSION,
        PROY.CODIGO AS COD_PROYECTO,
        PROY.NOMBRE AS NOMBRE_PROYECTO,
        PROY.VERSION,
        SPDD_BP_PROY_INV_ACTIVIDAD.ID_ACTIVIDAD,
        SPDD_BP_PROY_INV_ACTIVIDAD.CONSECUTIVO,
         actasc.ID_PA_ACTIVIDAD,
                        U.LOCALIDAD,
                        U.UPZ,
                        U.UPR,
                        U.BARRIO,
                        U.VEREDA,
                        U.DEP_MUNI,
                        U.DIRECCION,
                        COUNT(*) AS NUMERO_REGISTROS
            FROM spdd_pa_actividad_asociada_his actasc
            INNER join spdd_bp_proy_inv_actividad on spdd_bp_proy_inv_actividad.id_actividad = actasc.id_actividad
            INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE ON SPDD_BP_PROY_INV_ACTIVIDAD.ID_LS_UNIDAD_MEDIDA = SPDD_ARGUMENTO_LISTA_SIMPLE.ID_ARGUMENTO
            INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE TIPO_POBLACION ON TIPO_POBLACION.ID_ARGUMENTO = actasc.ID_LS_POBLACION
            INNER join spdd_bp_proy_inv_producto prod on prod.id_producto = spdd_bp_proy_inv_actividad.id_producto
            INNER join spdd_bp_proy_inv_meta_plan meta on meta.id_proy_meta_plan = prod.id_proy_meta_plan
            INNER join spdd_bp_proy_inv_especif obj on obj.id_proy_obj_especif = meta.id_proy_obj_especif
            INNER join spdd_bp_proyecto_inversion proy on proy.id_proy_inversion = obj.id_proy_inversion
            INNER JOIN (
                SELECT codigo_proyecto, id_plan_desarrollo, codigo_distrital, mes, year
                FROM (
                   SELECT codigo_proyecto, id_plan_desarrollo, codigo_distrital, mes, year,
                       ROW_NUMBER() OVER (PARTITION BY codigo_proyecto, id_plan_desarrollo, codigo_distrital
                                          ORDER BY year DESC) AS rn
                    FROM SPDD_INFORMACION_PRESUPUESTAL
                )
                WHERE rn = 1
            ) SPDD_INFORMACION_PRESUPUESTAL 
            ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = PROY.CODIGO
               AND SPDD_INFORMACION_PRESUPUESTAL.ID_PLAN_DESARROLLO = PROY.ID_PLAN_DESARROLLO  
               AND SPDD_INFORMACION_PRESUPUESTAL.CODIGO_DISTRITAL = PROY.CODIGO_ENTIDAD
             -- Subconsulta para obtener la version máxima
            INNER JOIN (
                SELECT 
                    CODIGO, 
                    CODIGO_ENTIDAD, 
                    ID_PLAN_DESARROLLO,
                    MAX(VERSION) AS MAX_VERSION
                FROM 
                    SPDD_BP_PROYECTO_INVERSION 
                WHERE 
                    ACTUALIZADO = 0
                GROUP BY 
                    CODIGO, CODIGO_ENTIDAD, ID_PLAN_DESARROLLO
            ) max_pro ON proy.CODIGO = max_pro.CODIGO 
                      AND proy.CODIGO_ENTIDAD = max_pro.CODIGO_ENTIDAD
                      AND proy.ID_PLAN_DESARROLLO = max_pro.ID_PLAN_DESARROLLO
                      AND proy.VERSION = max_pro.MAX_VERSION		  
            INNER JOIN SPDD_PDD ON SPDD_PDD.ID_PLAN_DESARROLLO = PROY.ID_PLAN_DESARROLLO 
            INNER JOIN SPDD_REPORTE_ENTIDAD ON SPDD_REPORTE_ENTIDAD.CODIGO_DISTRITAL = PROY.CODIGO_ENTIDAD
            INNER JOIN SPDD_PA_ACT_UBICACION_HIS UBI ON UBI.ID_PA_ACTIVIDAD = ACTASC.ID_PA_ACTIVIDAD AND UBI.VERSION_ACT = ACTASC.VERSION 
            INNER JOIN  V_DATOS_UBICACION U ON UBI.ID_PA_UBICACION = U.ID_PA_UBICACION 
        WHERE
            PROY.ACTUALIZADO = 0

	    /* RQ-304-2025: Aplicar inconsistencia solo a actividades en estado EJECUCIÓN */
	    AND actasc.ID_LS_ESTADO =
	        (SELECT VALOR
	         FROM SPDD_REGLA_NEGOCIO_LS
	         WHERE LLAVE = 'PA_ESTADO_ACTIVIDAD_EJECUCION')
	    /* Fin RQ-304-2025 */

        GROUP BY 
            PROY.id_plan_desarrollo, 
            PROY.CODIGO_ENTIDAD,
            SPDD_BP_PROY_INV_ACTIVIDAD.CONSECUTIVO || '-' || SPDD_BP_PROY_INV_ACTIVIDAD.PROCESO || ' ' || SPDD_BP_PROY_INV_ACTIVIDAD.MAGNITUD || ' ' || SPDD_ARGUMENTO_LISTA_SIMPLE.RESULTADO || ' ' || SPDD_BP_PROY_INV_ACTIVIDAD.DESCRIPCION || ' - ' || 'Poblacion (' || TIPO_POBLACION.RESULTADO || ')',
            SPDD_PDD.NOMBRE_PLAN,
            SPDD_REPORTE_ENTIDAD.NOMBRE,
            SPDD_INFORMACION_PRESUPUESTAL.YEAR,
            PROY.ID_PROY_INVERSION,
            PROY.CODIGO,
            PROY.NOMBRE,
            PROY.VERSION,
            SPDD_BP_PROY_INV_ACTIVIDAD.ID_ACTIVIDAD,
            SPDD_BP_PROY_INV_ACTIVIDAD.CONSECUTIVO,
            actasc.ID_PA_ACTIVIDAD,
            U.LOCALIDAD,
            U.UPZ,
            U.UPR,
            U.BARRIO,
            U.VEREDA,
            U.DEP_MUNI,
            U.DIRECCION
        HAVING COUNT(*)>1) TABLA
        INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA_HIS PA ON PA.ID_ACTIVIDAD = TABLA.ID_ACTIVIDAD
        INNER JOIN SPDD_PA_ACT_UBICACION_HIS UB ON UB.ID_PA_ACTIVIDAD = PA.ID_PA_ACTIVIDAD AND UB.VERSION_ACT = PA.VERSION 
        INNER JOIN V_DATOS_UBICACION VISTA ON VISTA.ID_PA_UBICACION = UB.ID_PA_UBICACION
            AND NVL(VISTA.LOCALIDAD,'N/A') = NVL(TABLA.LOCALIDAD,'N/A')
            AND NVL(VISTA.UPZ,'N/A') = NVL(TABLA.UPZ,'N/A')
            AND NVL(VISTA.UPR,'N/A') = NVL(TABLA.UPR,'N/A')
            AND NVL(VISTA.BARRIO,'N/A') = NVL(TABLA.BARRIO,'N/A')
            AND NVL(VISTA.VEREDA,'N/A') = NVL(TABLA.VEREDA,'N/A')
            AND NVL(VISTA.DEP_MUNI,'N/A') = NVL(TABLA.DEP_MUNI,'N/A')
            AND NVL(VISTA.DIRECCION,'N/A') = NVL(TABLA.DIRECCION,'N/A')
  GRANT SELECT ON "SPDD"."V_REPORTE_INCO_UBICA_INV_22_HIS" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_REPORTE_INCO_UBICA_INV_22_HIS" TO "SPDD_CONSULTA"
