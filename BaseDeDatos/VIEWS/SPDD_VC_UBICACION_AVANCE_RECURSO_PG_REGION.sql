--------------------------------------------------------
--  DDL for View SPDD_VC_UBICACION_AVANCE_RECURSO_PG_REGION
--------------------------------------------------------

  CREATE OR REPLACE FORCE EDITIONABLE VIEW "SPDD"."SPDD_VC_UBICACION_AVANCE_RECURSO_PG_REGION" ("OBJECTID", "ID_GEO_UBIC_PG", "NOMB_PDD", "NOMB_PDL", "RECURSOS_PRESUPUESTO", "RECURSOS_EJECUTADOS", "NOMB_LOCALIDAD", "NOM_ACTIVIDAD", "NOM_PROYECTO", "NOM_ENTIDAD", "NOMB_UPZ", "NOMB_UPR", "NIVEL1", "NIVEL2", "NIVEL3", "NIVEL4", "NIVEL5", "NIVEL6", "NIVEL7", "PROY_ESTRATEGICO", "META_RESULTADO", "META_PRODUCTO", "VIGENCIA", "SECTORES_ADMIN", "EQUIPAMIENTO", "POLITICA_PUBLICA", "PLAN_EJECUCION", "TEMAS_TRANSVERSALES", "PROY_INVERSION", "URL_EBI", "AVANCE_PLAN_UBICACION", "NOMB_UBICACION", "DIRECCION_UBICACION", "NOMB_BARRIO", "NOMB_VEREDA", "VIG_ACTUAL", "SHAPE") AS WITH plan_actual AS (
    SELECT DISTINCT
        nombre_plan
    FROM V_PLAN_DESARROLLO_NIVEL
    WHERE plan_actual = 1
),
base_raw AS (
    SELECT
        t.objectid,
        t.id_geo_ubic_pg,
        t.nomb_pdd,
        t.nomb_pdl,
        t.recursos_presupuesto,
        t.recursos_ejecutados,
        --t.nomb_localidad,
        REGEXP_REPLACE(t.nomb_localidad, '^[0-9]+-', '') AS nomb_localidad,
        t.nom_actividad,
        t.nom_proyecto,
        t.nom_entidad,
        --t.nomb_upz,
        REGEXP_REPLACE(t.nomb_upz, '^[0-9]+-', '') AS nomb_upz,
        t.nomb_upr,
        t.nivel1,
        t.nivel2,
        t.nivel3,
        t.nivel4,
        t.nivel5,
        t.nivel6,
        t.nivel7,
        t.proy_estrategico,
        t.meta_resultado,
        t.meta_producto,
        t.vigencia,
        t.fecha_vigencia,
        t.sectores_admin,
        t.equipamiento,
        t.politica_publica,
        t.plan_ejecucion,
        t.temas_transversales,
        t.proy_inversion,
        t.url_ebi,
        t.avance_plan_ubicacion,
        --t.nomb_ubicacion,
        ubi.denominacion as nomb_ubicacion,
        t.direccion_ubicacion,
        t.nomb_barrio,
        t.nomb_vereda,
        CASE WHEN pa.nombre_plan IS NOT NULL THEN 1 ELSE 0 END AS vig_actual,
        c.shape
    FROM SPDD.SPDD_GEO_VC_UBICACION_PG_100M c
    JOIN SPDD.VC_AVANCE_RECURSOS_PROYECTO_PG_VISOR t
        ON t.id_geo_ubic_pg = c.id_geo_ubic_pg
    LEFT JOIN plan_actual pa
        ON pa.nombre_plan = t.nomb_pdd
    JOIN  V_DATOS_UBICACION ubi
      ON t.id_ubicacion = ubi.ID_PA_UBICACION
    WHERE t.nomb_pdd IS NOT NULL
      AND t.vigencia IS NOT NULL
      AND c.shape IS NOT NULL
      AND t.nomb_ubicacion <> 'Localidad'
),
avance_actual AS (
    SELECT
        id_geo_ubic_pg,
        nomb_pdd,
        MAX(NVL(avance_plan_ubicacion, 0)) KEEP (
            DENSE_RANK LAST ORDER BY
                CASE WHEN fecha_vigencia IS NULL THEN 0 ELSE 1 END,
                fecha_vigencia,
                vigencia,
                objectid
        ) AS avance_plan_ubicacion
    FROM base_raw
    GROUP BY id_geo_ubic_pg, nomb_pdd
),
base AS (
    SELECT
        br.objectid,
        br.id_geo_ubic_pg,
        br.nomb_pdd,
        br.nomb_pdl,
        br.recursos_presupuesto,
        br.recursos_ejecutados,
        br.nomb_localidad,
        br.nom_actividad,
        br.nom_proyecto,
        br.nom_entidad,
        br.nomb_upz,
        br.nomb_upr,
        br.nivel1,
        br.nivel2,
        br.nivel3,
        br.nivel4,
        br.nivel5,
        br.nivel6,
        br.nivel7,
        br.proy_estrategico,
        br.meta_resultado,
        br.meta_producto,
        br.vigencia,
        br.fecha_vigencia,
        br.sectores_admin,
        br.equipamiento,
        br.politica_publica,
        br.plan_ejecucion,
        br.temas_transversales,
        br.proy_inversion,
        br.url_ebi,
        aa.avance_plan_ubicacion,
        br.nomb_ubicacion,
        br.direccion_ubicacion,
        br.nomb_barrio,
        br.nomb_vereda,
        br.vig_actual,
        br.shape
    FROM base_raw br
    JOIN avance_actual aa
        ON aa.id_geo_ubic_pg = br.id_geo_ubic_pg
       AND aa.nomb_pdd = br.nomb_pdd
),
detalle AS (
    SELECT DISTINCT
        --objectid,
        id_geo_ubic_pg,
        nomb_pdd,
        nomb_pdl,
        recursos_presupuesto,
        recursos_ejecutados,
        nomb_localidad,
        nom_actividad,
        nom_proyecto,
        nom_entidad,
        nomb_upz,
        nomb_upr,
        nivel1,
        nivel2,
        nivel3,
        nivel4,
        nivel5,
        nivel6,
        nivel7,
        proy_estrategico,
        meta_resultado,
        meta_producto,
        vigencia,
        sectores_admin,
        equipamiento,
        politica_publica,
        plan_ejecucion,
        temas_transversales,
        proy_inversion,
        url_ebi,
        avance_plan_ubicacion,
        nomb_ubicacion,
        direccion_ubicacion,
        nomb_barrio,
        nomb_vereda,
        vig_actual,
        shape
    FROM base
),
fila_total_key AS (
    SELECT
        id_geo_ubic_pg,
        nomb_pdd,
        MAX(objectid) KEEP (
            DENSE_RANK LAST ORDER BY
                CASE WHEN fecha_vigencia IS NULL THEN 0 ELSE 1 END,
                fecha_vigencia,
                vigencia,
                objectid
        ) AS objectid
    FROM base
    GROUP BY id_geo_ubic_pg, nomb_pdd
),
fila_total AS (
    SELECT b.*
    FROM base b
    JOIN fila_total_key k
        ON k.id_geo_ubic_pg = b.id_geo_ubic_pg
       AND k.nomb_pdd = b.nomb_pdd
       AND k.objectid = b.objectid
),
total_plan AS (
    SELECT
        id_geo_ubic_pg,
        nomb_pdd,
        SUM(NVL(recursos_presupuesto, 0)) AS recursos_presupuesto,
        SUM(NVL(recursos_ejecutados, 0)) AS recursos_ejecutados
    FROM (
        SELECT DISTINCT
            id_geo_ubic_pg,
            nomb_pdd,
            vigencia,
            recursos_presupuesto,
            recursos_ejecutados
        FROM base
    )
    GROUP BY id_geo_ubic_pg, nomb_pdd
)
SELECT
    id_geo_ubic_pg AS objectid,
    id_geo_ubic_pg,
    nomb_pdd,
    nomb_pdl,
    recursos_presupuesto,
    recursos_ejecutados,
    nomb_localidad,
    nom_actividad,
    nom_proyecto,
    nom_entidad,
    nomb_upz,
    nomb_upr,
    nivel1,
    nivel2,
    nivel3,
    nivel4,
    nivel5,
    nivel6,
    nivel7,
    proy_estrategico,
    meta_resultado,
    meta_producto,
    vigencia,
    sectores_admin,
    equipamiento,
    politica_publica,
    plan_ejecucion,
    temas_transversales,
    proy_inversion,
    url_ebi,
    avance_plan_ubicacion,
    nomb_ubicacion,
    direccion_ubicacion,
    nomb_barrio,
    nomb_vereda,
    vig_actual,
    shape
FROM detalle

UNION ALL

SELECT
    ft.id_geo_ubic_pg AS objectid,
    ft.id_geo_ubic_pg,
    ft.nomb_pdd,
    ft.nomb_pdl,
    tp.recursos_presupuesto,
    tp.recursos_ejecutados,
    ft.nomb_localidad,
    CAST(NULL AS VARCHAR2(4000)) AS nom_actividad,
    CAST(NULL AS VARCHAR2(4000)) AS nom_proyecto,
    CAST(NULL AS VARCHAR2(4000)) AS nom_entidad,
    ft.nomb_upz,
    ft.nomb_upr,
    ft.nivel1,
    ft.nivel2,
    ft.nivel3,
    ft.nivel4,
    ft.nivel5,
    ft.nivel6,
    ft.nivel7,
    ft.proy_estrategico,
    ft.meta_resultado,
    ft.meta_producto,
    'TOTAL PLAN' AS vigencia,
    ft.sectores_admin,
    ft.equipamiento,
    ft.politica_publica,
    ft.plan_ejecucion,
    ft.temas_transversales,
    ft.proy_inversion,
    ft.url_ebi,
    ft.avance_plan_ubicacion,
    ft.nomb_ubicacion,
    ft.direccion_ubicacion,
    ft.nomb_barrio,
    ft.nomb_vereda,
    ft.vig_actual,
    ft.shape
FROM fila_total ft
JOIN total_plan tp
    ON tp.id_geo_ubic_pg = ft.id_geo_ubic_pg
   AND tp.nomb_pdd = ft.nomb_pdd
  GRANT SELECT ON "SPDD"."SPDD_VC_UBICACION_AVANCE_RECURSO_PG_REGION" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_VC_UBICACION_AVANCE_RECURSO_PG_REGION" TO "SPDD_CONSULTA"
