--------------------------------------------------------
--  DDL for View V_DATOS_UBICACION
--------------------------------------------------------

  CREATE OR REPLACE FORCE EDITIONABLE VIEW "SPDD"."V_DATOS_UBICACION" ("DENOMINACION", "META_PLAN", "CAPA_DE_REFERENCIA", "NOMBRE", "DIRECCION", "COORDENADAS", "LOCALIDAD", "COD_LOCALIDAD", "UPR", "UPZ", "BARRIO", "VEREDA", "DEP_MUNI", "NIVEL_GEOGRAFICO", "TIPO_GEOMETRIA", "ID_PA_UBICACION") AS SELECT 
    ubi.id_pa_ubicacion || ' ' || ubi.denominacion AS denominacion,
    mp.id_meta_producto || ' ' || ls.resultado || ' ' || mp.magnitud || ' ' || ls1.resultado || ' ' || mp.complemento AS meta_plan,
    CASE
        WHEN ubi.id_ubic_copia IS NULL THEN 'Capa de Seguimiento de la Inversion'
        ELSE tem.nom_tematica
    END AS capa_de_referencia,
    (CASE
        WHEN limite.nivel_geografico = 0 THEN 'Distrital'
        WHEN detlocpt.nombre IS NOT NULL THEN detlocpt.nombre
        ELSE detdeppt.nombre
    END) AS nombre,
    (CASE
        WHEN detlocpt.direccion IS NOT NULL THEN detlocpt.direccion
        ELSE detdeppt.direccion
    END) AS direccion,
    NVL2(ubipt.longitud, ubipt.longitud || ';' || ubipt.latitud, NULL) AS coordenadas,
	limite.nombre 			AS 	localidad,
    limite.cod_localidad 	AS	cod_localidad,
    (CASE
        WHEN detlocpt.cod_upz IS NOT NULL AND NOT REGEXP_LIKE(detlocpt.cod_upz, '^[[:digit:]]+$') THEN detlocpt.nom_upz
        ELSE detlocpt.nom_upr
    END) AS upr,
    (CASE
        WHEN REGEXP_LIKE(detlocpt.cod_upz, '^[[:digit:]]+$') THEN detlocpt.nom_upz
        ELSE NULL
    END) AS upz,
    detlocpt.nom_barrio AS barrio,
    detlocpt.nom_vereda AS vereda,
    CASE
        WHEN detdeppt.nom_departamento IS NULL THEN ''
        ELSE detdeppt.nom_departamento || '/' || detdeppt.nom_municipio
    END AS dep_muni,
    DECODE(limite.nivel_geografico, 0, 'Distrital', 1, 'Localidad', 2, 'Regional Cundinamarca', 3, 'Regional Colombia') AS nivel_geografico,
    'PUNTO' AS tipo_geometria,
    ubi.id_pa_ubicacion
FROM 
    spdd_pa_actividad_asociada aso
    INNER JOIN spdd_pa_act_ubicacion ubi ON ubi.id_pa_actividad = aso.id_pa_actividad
    INNER JOIN spdd_pdd_meta_producto mp ON mp.id_meta_producto = ubi.id_meta_plan
    INNER JOIN spdd_argumento_lista_simple ls ON ls.id_argumento = mp.id_ls_verbo
    INNER JOIN spdd_argumento_lista_simple ls1 ON ls1.id_argumento = mp.id_ls_unidad_medida
    INNER JOIN spdd_geo_tematic_tx tem ON tem.id_tematica = ubi.cod_tematica
    INNER JOIN spdd_geo_limit limite ON limite.objectid = ubi.cod_limit
    INNER JOIN spdd_geo_ubicacion_pt_act_tx ubipttx ON ubipttx.cod_activity = ubi.id_pa_ubicacion
    LEFT JOIN spdd_geo_ubicacion_pt ubipt ON ubipt.objectid = ubipttx.cod_ubicacion
    LEFT JOIN spdd_ubi_detalle_localidad_pt detlocpt ON detlocpt.id_ubic_pt_tx = ubipttx.id_ubic_pt_tx
    LEFT JOIN spdd_ubi_detalle_departamen_pt detdeppt ON detdeppt.id_ubic_pt_tx = ubipttx.id_ubic_pt_tx

UNION

SELECT 
    ubi.id_pa_ubicacion || ' ' || ubi.denominacion AS denominacion,
    mp.id_meta_producto || ' ' || ls.resultado || ' ' || mp.magnitud || ' ' || ls1.resultado || ' ' || mp.complemento AS meta_plan,
    CASE
        WHEN ubi.id_ubic_copia IS NULL THEN 'Capa de Seguimiento de la Inversion'
        ELSE tem.nom_tematica
    END AS capa_de_referencia,
    (CASE
        WHEN limite.nivel_geografico = 0 THEN 'Distrital'
        WHEN detlocpl.nombre IS NOT NULL THEN detlocpl.nombre
        ELSE detdeppl.nombre
    END) AS nombre,
    (CASE
        WHEN detlocpl.direccion IS NOT NULL THEN detlocpl.direccion
        ELSE detdeppl.direccion
    END) AS direccion,
    NVL2(ubipl.longitud, ubipl.longitud || ';' || ubipl.latitud, NULL) AS coordenadas,
    limite.nombre 			AS 	localidad,
    limite.cod_localidad 	AS	cod_localidad,
    (CASE
        WHEN detlocpl.cod_upz IS NOT NULL AND NOT REGEXP_LIKE(detlocpl.cod_upz, '^[[:digit:]]+$') THEN detlocpl.nom_upz
        ELSE detlocpl.nom_upr
    END) AS upr,
    (CASE
        WHEN REGEXP_LIKE(detlocpl.cod_upz, '^[[:digit:]]+$') THEN detlocpl.nom_upz
        ELSE NULL
    END) AS upz,
    detlocpl.nom_barrio AS barrio,
    detlocpl.nom_vereda AS vereda,
    CASE
        WHEN detdeppl.nom_departamento IS NULL THEN ''
        ELSE detdeppl.nom_departamento || '/' || detdeppl.nom_municipio
    END AS dep_muni,
    DECODE(limite.nivel_geografico, 0, 'Distrital', 1, 'Localidad', 2, 'Regional Cundinamarca', 3, 'Regional Colombia') AS nivel_geografico,
    'LINEA' AS tipo_geometria,
    ubi.id_pa_ubicacion
FROM 
    spdd_pa_actividad_asociada aso
    INNER JOIN spdd_pa_act_ubicacion ubi ON ubi.id_pa_actividad = aso.id_pa_actividad
    INNER JOIN spdd_pdd_meta_producto mp ON mp.id_meta_producto = ubi.id_meta_plan
    INNER JOIN spdd_argumento_lista_simple ls ON ls.id_argumento = mp.id_ls_verbo
    INNER JOIN spdd_argumento_lista_simple ls1 ON ls1.id_argumento = mp.id_ls_unidad_medida
    INNER JOIN spdd_geo_tematic_tx tem ON tem.id_tematica = ubi.cod_tematica
    INNER JOIN spdd_geo_limit limite ON limite.objectid = ubi.cod_limit
    INNER JOIN spdd_geo_ubicacion_pl_act_tx ubipltx ON ubipltx.cod_activity = ubi.id_pa_ubicacion
    LEFT JOIN spdd_geo_ubicacion_pl ubipl ON ubipl.objectid = ubipltx.cod_ubicacion
    LEFT JOIN spdd_ubi_detalle_localidad_pl detlocpl ON detlocpl.id_ubic_pl_tx = ubipltx.id_ubic_pl_tx
    LEFT JOIN spdd_ubi_detalle_departamen_pl detdeppl ON detdeppl.id_ubic_pl_tx = ubipltx.id_ubic_pl_tx

UNION

SELECT 
    ubi.id_pa_ubicacion || ' ' || ubi.denominacion AS denominacion,
    mp.id_meta_producto || ' ' || ls.resultado || ' ' || mp.magnitud || ' ' || ls1.resultado || ' ' || mp.complemento AS meta_plan,
    CASE
        WHEN ubi.id_ubic_copia IS NULL THEN 'Capa de Seguimiento de la Inversion'
        ELSE tem.nom_tematica
    END AS capa_de_referencia,
    (CASE
        WHEN limite.nivel_geografico = 0 THEN 'Distrital'
        WHEN detlocpg.nombre IS NOT NULL THEN detlocpg.nombre
        ELSE detdeppg.nombre
    END) AS nombre,
    (CASE
        WHEN detlocpg.direccion IS NOT NULL THEN detlocpg.direccion
        ELSE detdeppg.direccion
    END) AS direccion,
    NVL2(ubipg.longitud, ubipg.longitud || ';' || ubipg.latitud, NULL) AS coordenadas,
    limite.nombre 			AS 	localidad,
    limite.cod_localidad 	AS	cod_localidad,
    (CASE
        WHEN detlocpg.cod_upz IS NOT NULL AND NOT REGEXP_LIKE(detlocpg.cod_upz, '^[[:digit:]]+$') THEN detlocpg.nom_upz
        ELSE detlocpg.nom_upr
    END) AS upr,
    (CASE
        WHEN REGEXP_LIKE(detlocpg.cod_upz, '^[[:digit:]]+$') THEN detlocpg.nom_upz
        ELSE NULL
    END) AS upz,
    detlocpg.nom_barrio AS barrio,
    detlocpg.nom_vereda AS vereda,
    CASE
        WHEN detdeppg.nom_departamento IS NULL THEN ''
        ELSE detdeppg.nom_departamento || '/' || detdeppg.nom_municipio
    END AS dep_muni,
    DECODE(limite.nivel_geografico, 0, 'Distrital', 1, 'Localidad', 2, 'Regional Cundinamarca', 3, 'Regional Colombia') AS nivel_geografico,
    'POLIGONO' AS tipo_geometria,
    ubi.id_pa_ubicacion
FROM 
    spdd_pa_actividad_asociada aso
    INNER JOIN spdd_pa_act_ubicacion ubi ON ubi.id_pa_actividad = aso.id_pa_actividad
    INNER JOIN spdd_pdd_meta_producto mp ON mp.id_meta_producto = ubi.id_meta_plan
    INNER JOIN spdd_argumento_lista_simple ls ON ls.id_argumento = mp.id_ls_verbo
    INNER JOIN spdd_argumento_lista_simple ls1 ON ls1.id_argumento = mp.id_ls_unidad_medida
    INNER JOIN spdd_geo_tematic_tx tem ON tem.id_tematica = ubi.cod_tematica
    INNER JOIN spdd_geo_limit limite ON limite.objectid = ubi.cod_limit
    INNER JOIN spdd_geo_ubicacion_pg_act_tx ubipgtx ON ubipgtx.cod_activity = ubi.id_pa_ubicacion
    LEFT JOIN spdd_geo_ubicacion_pg ubipg ON ubipg.objectid = ubipgtx.cod_ubicacion
    LEFT JOIN spdd_ubi_detalle_localidad_pg detlocpg ON detlocpg.id_ubic_pg_tx = ubipgtx.id_ubic_pg_tx
    LEFT JOIN spdd_ubi_detalle_departamen_pg detdeppg ON detdeppg.id_ubic_pg_tx = ubipgtx.id_ubic_pg_tx
  GRANT SELECT ON "SPDD"."V_DATOS_UBICACION" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_DATOS_UBICACION" TO "SPDD_CONSULTA"
