--------------------------------------------------------
--  DDL for View VW_INDICADOR_FISICO_ENTIDAD_HIS
--------------------------------------------------------

  CREATE OR REPLACE FORCE NONEDITIONABLE VIEW "SPDD"."VW_INDICADOR_FISICO_ENTIDAD_HIS" ("ID_PLAN_DESARROLLO", "NOMBRE_PLAN", "VIGENCIA", "MAGNITUD_PROGRAMADO", "MAGNITUD_EJECUTADO", "RECURSO_PROGRAMADO", "RECURSO_EJECUTADO", "DE_LA_VIGENCIA", "CODIGO_DISTRITAL", "NOMBRE", "FECHA_REPORTE") AS SELECT  ID_PLAN_DESARROLLO,
        ID_PLAN_DESARROLLO||'-'||NOMBRE_PLAN                                            AS NOMBRE_PLAN,
        VIGENCIA,
        SUM(MAGNITUD)                                                                   AS MAGNITUD_PROGRAMADO,
        SUM(EJECUTADO)                                                                  AS MAGNITUD_EJECUTADO,
        ROUND((SUM(RECURSOS)/100000000),2)                                              AS RECURSO_PROGRAMADO,
        ROUND((SUM(RECURSO_EJECUTADO)/100000000),2)                                     AS RECURSO_EJECUTADO,
        CASE WHEN SUM(MAGNITUD) = 0 THEN 0
            ELSE ((ROUND((SUM(EJECUTADO)/SUM(MAGNITUD) * 100),2))/100000000)  END       AS DE_LA_VIGENCIA,
        CODIGO_DISTRITAL,
        NOMBRE,
        FECHA_REPORTE
    FROM (
           SELECT   
                    DESA_ANUA.ID_PA_UBICACION,
                    DESA.VIGENCIA,
                    --NVL(DESA.MAGNITUD, 0)        AS MAGNITUD,
                    (SELECT SUM(H.MAGNITUD) --INTO V_RESULTADO 
                        FROM SPDD_PA_ACT_UBI_DESAGREGAC_HIS H
                        INNER JOIN SPDD_PA_ACT_UBI_DESAG_ANUA_HIS A ON A.ID_DESAGREGA = H.ID_DESAGREGA AND A.VERSION = H.VERSION_DESAG_ANUA 
                        INNER JOIN SPDD_PA_ACT_UBICACION_HIS UH ON UH.ID_PA_UBICACION = A.ID_PA_UBICACION AND UH.VERSION = A.VERSION_UBI  
                        WHERE UH.ID_PA_ACTIVIDAD = ACT_ASO.ID_PA_ACTIVIDAD 
                        AND A.VIGENCIA = DESA.VIGENCIA 
                        AND H.VERSION IN (SELECT NVL(MAX(UH2.VERSION),0) 
                                          FROM SPDD_PA_ACT_UBICACION_HIS UH2
                                          WHERE UH2.ID_PA_ACTIVIDAD = ACT_ASO.ID_PA_ACTIVIDAD
                                                AND UH2.VERSION IN (SELECT MAX(W.VERSION) FROM SPDD.SPDD_PA_ACTIVIDAD_ASOCIADA_HIS W 
                                                                    INNER JOIN SPDD.SPDD_PA_AFS_PLAN_APERTURA APE ON APE.ID_APERTURA = W.VERSION 
                                                                    INNER JOIN SPDD.SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
                                                                    WHERE  W.ID_PA_ACTIVIDAD = ACT_ASO.ID_PA_ACTIVIDAD
                                                                           AND PLAN.VIGENCIA = DESA.VIGENCIA 
                                                                           AND PLAN.ID_LS_PROCESO = 563))) AS MAGNITUD,
                    -- NVL(DESA.RECURSOS, 0)        AS RECURSOS,                                                                           
                    (SELECT SUM(H.RECURSOS) 
                        FROM SPDD_PA_ACT_UBI_DESAGREGAC_HIS H
                        INNER JOIN SPDD_PA_ACT_UBI_DESAG_ANUA_HIS A ON A.ID_DESAGREGA = H.ID_DESAGREGA AND A.VERSION = H.VERSION_DESAG_ANUA 
                        INNER JOIN SPDD_PA_ACT_UBICACION_HIS UH ON UH.ID_PA_UBICACION = A.ID_PA_UBICACION AND UH.VERSION = A.VERSION_UBI  
                        WHERE UH.ID_PA_ACTIVIDAD = ACT_ASO.ID_PA_ACTIVIDAD 
                        AND A.VIGENCIA = DESA.VIGENCIA 
                        AND H.VERSION IN (SELECT NVL(MAX(UH2.VERSION),0) 
                                          FROM SPDD_PA_ACT_UBICACION_HIS UH2
                                          WHERE UH2.ID_PA_ACTIVIDAD = ACT_ASO.ID_PA_ACTIVIDAD
                                                AND UH2.VERSION IN (SELECT MAX(W.VERSION) FROM SPDD.SPDD_PA_ACTIVIDAD_ASOCIADA_HIS W 
                                                                    INNER JOIN SPDD.SPDD_PA_AFS_PLAN_APERTURA APE ON APE.ID_APERTURA = W.VERSION 
                                                                    INNER JOIN SPDD.SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
                                                                    WHERE  W.ID_PA_ACTIVIDAD = ACT_ASO.ID_PA_ACTIVIDAD
                                                                           AND PLAN.VIGENCIA = DESA.VIGENCIA 
                                                                           AND PLAN.ID_LS_PROCESO = 563))) AS RECURSOS,                                                                           
                    SPN.COD_NIVEL,
                    SPN.DESCRIPCION              AS DES_NIVEL,
                    PDD.ID_PLAN_DESARROLLO,
                    PDD.NOMBRE_PLAN,
                    ---  NVL(MAG_VIG.MAGNITUD_ENT, 0) AS EJECUTADO,
                    (SELECT SUM(NVL(V.MAGNITUD_ENT,0))  
                        FROM SPDD.SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS V
                        INNER JOIN SPDD.SPDD_PA_ACT_UBI_SEG_MAG_HIS M ON M.ID_UBI_SEG = V.ID_UBI_SEG AND M.VERSION = V.VERSION_SEG_MAG  
                        INNER JOIN SPDD.SPDD_PA_ACT_UBICACION_HIS UH ON UH.ID_PA_UBICACION = M.ID_PA_UBICACION AND M.VERSION_UBI = UH.VERSION 
                        WHERE UH.ID_PA_ACTIVIDAD = ACT_ASO.ID_PA_ACTIVIDAD --UH.ID_PA_ACTIVIDAD --ACT_ASO.ID_PA_ACTIVIDAD 
                        AND UH.ID_PA_ACTIVIDAD = UBI.ID_PA_ACTIVIDAD
                        AND UH.ID_PA_UBICACION = UBI.ID_PA_UBICACION
                        AND V.VIGENCIA = DESA.VIGENCIA 
                        AND M.YEAR_FINANCIACION = DESA.VIGENCIA
                        AND V.VERSION IN (SELECT MAX(W.VERSION) FROM SPDD.SPDD_PA_ACT_UBI_SEG_MAG_HIS W 
                                            INNER JOIN SPDD.SPDD_PA_ACT_UBICACION_HIS UH2 ON UH2.ID_PA_UBICACION = W.ID_PA_UBICACION AND W.VERSION_UBI = UH2.VERSION 
                                            WHERE UH2.ID_PA_UBICACION = UH.ID_PA_UBICACION 
                                            AND W.year_financiacion = DESA.VIGENCIA)
                                            AND M.ID_PLANIFICACION IN (SELECT MAX(W.ID_PLANIFICACION) 
                                                                        FROM SPDD.SPDD_PA_ACT_UBI_SEG_MAG_HIS W 
                                                                        INNER JOIN SPDD.SPDD_PA_ACT_UBICACION_HIS UH2 ON UH2.ID_PA_UBICACION = W.ID_PA_UBICACION AND W.VERSION_UBI = UH2.VERSION 
                                                                        WHERE   UH2.ID_PA_UBICACION = UH.ID_PA_UBICACION 
                                                                        AND     W.year_financiacion = DESA.VIGENCIA)) AS EJECUTADO, 
                   -- NVL(MAG_VIG.RECURSOS, 0)     AS RECURSO_EJECUTADO,                                                                             
                   (SELECT SUM(NVL(V.RECURSOS,0))  
                        FROM SPDD.SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS V
                        INNER JOIN SPDD.SPDD_PA_ACT_UBI_SEG_MAG_HIS M ON M.ID_UBI_SEG = V.ID_UBI_SEG AND M.VERSION = V.VERSION_SEG_MAG  
                        INNER JOIN SPDD.SPDD_PA_ACT_UBICACION_HIS UH ON UH.ID_PA_UBICACION = M.ID_PA_UBICACION AND M.VERSION_UBI = UH.VERSION 
                        WHERE UH.ID_PA_ACTIVIDAD = ACT_ASO.ID_PA_ACTIVIDAD --UH.ID_PA_ACTIVIDAD --ACT_ASO.ID_PA_ACTIVIDAD 
                        AND UH.ID_PA_ACTIVIDAD = UBI.ID_PA_ACTIVIDAD
                        AND UH.ID_PA_UBICACION = UBI.ID_PA_UBICACION
                        AND V.VIGENCIA = DESA.VIGENCIA 
                        AND M.YEAR_FINANCIACION = DESA.VIGENCIA
                        AND V.VERSION IN (SELECT MAX(W.VERSION) FROM SPDD.SPDD_PA_ACT_UBI_SEG_MAG_HIS W 
                                            INNER JOIN SPDD.SPDD_PA_ACT_UBICACION_HIS UH2 ON UH2.ID_PA_UBICACION = W.ID_PA_UBICACION AND W.VERSION_UBI = UH2.VERSION 
                                            WHERE UH2.ID_PA_UBICACION = UH.ID_PA_UBICACION AND W.year_financiacion = DESA.VIGENCIA)
                                            AND M.ID_PLANIFICACION IN (SELECT MAX(W.ID_PLANIFICACION) 
                                                                        FROM SPDD.SPDD_PA_ACT_UBI_SEG_MAG_HIS W 
                                                                        INNER JOIN SPDD.SPDD_PA_ACT_UBICACION_HIS UH2 ON UH2.ID_PA_UBICACION = W.ID_PA_UBICACION AND W.VERSION_UBI = UH2.VERSION 
                                                                        WHERE UH2.ID_PA_UBICACION = UH.ID_PA_UBICACION 
                                                                        AND W.year_financiacion = DESA.VIGENCIA)) AS RECURSO_EJECUTADO,
                 -- MAG_VIG.VIGENCIA             AS VIG_SEG,
                  ENTIDAD.CODIGO_DISTRITAL,
                  ENTIDAD.NOMBRE,
                 (SELECT MAX(PLA.FECHA_REPORTE) 
                  FROM   SPDD.SPDD_PA_AFS_PLANIFICACION PLA
                  WHERE  PLA.VIGENCIA = DESA.VIGENCIA)   AS FECHA_REPORTE
           FROM SPDD_PA_ACT_UBI_DESAG_ANUA_HIS DESA_ANUA
                    INNER JOIN SPDD_PA_ACT_UBI_DESAGREGAC_HIS DESA
                                ON DESA.ID_DESAGREGA = DESA_ANUA.ID_DESAGREGA AND DESA_ANUA.VERSION = DESA.VERSION_DESAG_ANUA
                    INNER JOIN SPDD_PA_ACT_UBICACION_HIS UBI
                                ON UBI.ID_PA_UBICACION = DESA_ANUA.ID_PA_UBICACION AND UBI.VERSION = DESA_ANUA.VERSION_UBI
                    INNER JOIN SPDD_PDD_META_PRODUCTO MP ON MP.ID_META_PRODUCTO = UBI.ID_META_PLAN
                    INNER JOIN SPDD_PDD_META_RESULTADO MR ON MR.ID_META_RESULTADO = MP.ID_META_RESULTADO
                    INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO SPNA on MR.ID_PROY_ESTRATEGICO = SPNA.ID_ATRIBUTO
                    INNER JOIN SPDD_PDD_NIVEL SPN on SPNA.ID_PDD_NIVEL = SPN.ID_PDD_NIVEL
                    INNER JOIN SPDD_PDD PDD on SPN.ID_PLAN_DESARROLLO = PDD.ID_PLAN_DESARROLLO
                    INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA_HIS ACT_ASO
                                ON UBI.ID_PA_ACTIVIDAD = ACT_ASO.ID_PA_ACTIVIDAD AND UBI.VERSION_ACT = ACT_ASO.VERSION 
                    INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD PROY_ACT
                                ON ACT_ASO.ID_ACTIVIDAD = PROY_ACT.ID_ACTIVIDAD
                    INNER JOIN SPDD_BP_PROY_INV_PRODUCTO PROY_PROD
                                ON PROY_ACT.ID_PRODUCTO = PROY_PROD.ID_PRODUCTO
                    INNER JOIN SPDD_BP_PROY_INV_META_PLAN SBPIMP
                                ON PROY_PROD.ID_PROY_META_PLAN = SBPIMP.ID_PROY_META_PLAN
                    INNER JOIN SPDD_BP_PROY_INV_ESPECIF SBPIE
                                ON SBPIMP.ID_PROY_OBJ_ESPECIF = SBPIE.ID_PROY_OBJ_ESPECIF
                    INNER JOIN SPDD_BP_PROYECTO_INVERSION SBPI
                                ON SBPIE.ID_PROY_INVERSION = SBPI.ID_PROY_INVERSION
                    INNER JOIN SPDD_REPORTE_ENTIDAD ENTIDAD
                                ON ENTIDAD.CODIGO_DISTRITAL = SBPI.CODIGO_ENTIDAD
                    INNER JOIN  SPDD_ENTIDAD SENT 
                                ON SENT.CODIGO_ENTIDAD = SBPI.CODIGO_ENTIDAD AND SENT.ID_BANCO_PROYECTO <> 4 
                    INNER JOIN SPDD_PA_AFS_PLAN_VALIDACION VALIDACION  
                                ON VALIDACION.ID_VALIDACION = UBI.ID_VALIDACION AND VALIDACION.CODIGO_ENTIDAD = ENTIDAD.CODIGO_DISTRITAL
                    INNER JOIN SPDD_PA_AFS_PLANIFICACION PLANIFICACION 
                                ON PLANIFICACION.ID_PLANIFICACION = VALIDACION.ID_PLANIFICACION 
                    WHERE   SBPI.ID_PLAN_LOCAL IS NULL
                    AND     DESA.VIGENCIA = DESA_ANUA.VIGENCIA 
                    AND     DESA_ANUA.VERSION IN (SELECT MAX(W.VERSION) FROM SPDD.SPDD_PA_ACTIVIDAD_ASOCIADA_HIS W 
                                                        INNER JOIN SPDD.SPDD_PA_AFS_PLAN_APERTURA APE ON APE.ID_APERTURA = W.VERSION 
                                                        INNER JOIN SPDD.SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
                                                        WHERE W.ID_PA_ACTIVIDAD = ACT_ASO.ID_PA_ACTIVIDAD)
           ORDER BY DESA_ANUA.ID_PA_UBICACION, DESA.VIGENCIA
       )
    GROUP BY  CODIGO_DISTRITAL, NOMBRE, VIGENCIA, ID_PLAN_DESARROLLO, NOMBRE_PLAN, FECHA_REPORTE
  GRANT SELECT ON "SPDD"."VW_INDICADOR_FISICO_ENTIDAD_HIS" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."VW_INDICADOR_FISICO_ENTIDAD_HIS" TO "SPDD_CONSULTA"
