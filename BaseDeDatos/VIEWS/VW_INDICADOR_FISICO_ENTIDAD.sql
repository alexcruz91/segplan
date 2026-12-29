--------------------------------------------------------
--  DDL for View VW_INDICADOR_FISICO_ENTIDAD
--------------------------------------------------------

  CREATE OR REPLACE FORCE NONEDITIONABLE VIEW "SPDD"."VW_INDICADOR_FISICO_ENTIDAD" ("ID_PLAN_DESARROLLO", "NOMBRE_PLAN", "VIGENCIA", "MAGNITUD_PROGRAMADO", "MAGNITUD_EJECUTADO", "RECURSO_PROGRAMADO", "RECURSO_EJECUTADO", "DE_LA_VIGENCIA", "CODIGO_DISTRITAL", "NOMBRE") AS SELECT ID_PLAN_DESARROLLO,
         ID_PLAN_DESARROLLO || '-'||NOMBRE_PLAN                                                       AS NOMBRE_PLAN,
         VIGENCIA,
         SUM(MAGNITUD)                                                                 AS MAGNITUD_PROGRAMADO,
         SUM(EJECUTADO)                                                                AS MAGNITUD_EJECUTADO,
         SUM(RECURSOS)                                                                 AS RECURSO_PROGRAMADO,
         SUM(RECURSO_EJECUTADO)                                                        AS RECURSO_EJECUTADO,
         CASE WHEN SUM(MAGNITUD) = 0 THEN 0
             ELSE TRUNC((SUM(EJECUTADO)/SUM(MAGNITUD) * 100),2) END                    AS DE_LA_VIGENCIA,
         CODIGO_DISTRITAL,
         NOMBRE
    FROM (
           SELECT DESA_ANUA.ID_PA_UBICACION,
                  DESA.VIGENCIA,
                  NVL(DESA.MAGNITUD, 0)        AS MAGNITUD,
                  NVL(DESA.RECURSOS, 0)        AS RECURSOS,
                  SPN.COD_NIVEL,
                  SPN.DESCRIPCION              AS DES_NIVEL,
                  PDD.ID_PLAN_DESARROLLO,
                  PDD.NOMBRE_PLAN,
                  NVL(MAG_VIG.MAGNITUD_ENT, 0) AS EJECUTADO,
                  NVL(MAG_VIG.RECURSOS, 0)     AS RECURSO_EJECUTADO,
                  MAG_VIG.VIGENCIA             AS VIG_SEG,
                  ENTIDAD.CODIGO_DISTRITAL,
                  ENTIDAD.NOMBRE
           FROM SPDD_PA_ACT_UBI_DESAGREGA_ANUA DESA_ANUA
                    INNER JOIN SPDD_PA_ACT_UBI_DESAGREGACION DESA
                               ON DESA.ID_DESAGREGA = DESA_ANUA.ID_DESAGREGA
                    INNER JOIN SPDD_PA_ACT_UBICACION UBI
                               ON UBI.ID_PA_UBICACION = DESA_ANUA.ID_PA_UBICACION
                    INNER JOIN SPDD_PDD_META_PRODUCTO MP ON MP.ID_META_PRODUCTO = UBI.ID_META_PLAN
                    INNER JOIN SPDD_PDD_META_RESULTADO MR ON MR.ID_META_RESULTADO = MP.ID_META_RESULTADO
                    INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO SPNA on MR.ID_PROY_ESTRATEGICO = SPNA.ID_ATRIBUTO
                    INNER JOIN SPDD_PDD_NIVEL SPN on SPNA.ID_PDD_NIVEL = SPN.ID_PDD_NIVEL
                    INNER JOIN SPDD_PDD PDD on SPN.ID_PLAN_DESARROLLO = PDD.ID_PLAN_DESARROLLO
                    LEFT JOIN SPDD_PA_ACT_UBI_SEG_MAG SEG_MAG
                              ON SEG_MAG.ID_PA_UBICACION = UBI.ID_PA_UBICACION
                    LEFT JOIN SPDD_PA_ACT_UBI_SEG_MAG_VIG MAG_VIG
                              ON MAG_VIG.ID_UBI_SEG = SEG_MAG.ID_UBI_SEG
                                  AND MAG_VIG.VIGENCIA = DESA.VIGENCIA
                    INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA ACT_ASO
                               on UBI.ID_PA_ACTIVIDAD = ACT_ASO.ID_PA_ACTIVIDAD
                    INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD PROY_ACT
                               on ACT_ASO.ID_ACTIVIDAD = PROY_ACT.ID_ACTIVIDAD
                    INNER JOIN SPDD_BP_PROY_INV_PRODUCTO PROY_PROD
                               on PROY_ACT.ID_PRODUCTO = PROY_PROD.ID_PRODUCTO
                    INNER JOIN SPDD_BP_PROY_INV_META_PLAN SBPIMP
                               on PROY_PROD.ID_PROY_META_PLAN = SBPIMP.ID_PROY_META_PLAN
                    INNER JOIN SPDD_BP_PROY_INV_ESPECIF SBPIE
                               on SBPIMP.ID_PROY_OBJ_ESPECIF = SBPIE.ID_PROY_OBJ_ESPECIF
                    INNER JOIN SPDD_BP_PROYECTO_INVERSION SBPI
                               on SBPIE.ID_PROY_INVERSION = SBPI.ID_PROY_INVERSION
                    INNER JOIN SPDD_REPORTE_ENTIDAD ENTIDAD
                               on ENTIDAD.CODIGO_DISTRITAL = SBPI.CODIGO_ENTIDAD
           ORDER BY DESA_ANUA.ID_PA_UBICACION, DESA.VIGENCIA
       )
    GROUP BY CODIGO_DISTRITAL, NOMBRE, VIGENCIA, ID_PLAN_DESARROLLO, NOMBRE_PLAN
  GRANT SELECT ON "SPDD"."VW_INDICADOR_FISICO_ENTIDAD" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."VW_INDICADOR_FISICO_ENTIDAD" TO "SPDD_CONSULTA"
