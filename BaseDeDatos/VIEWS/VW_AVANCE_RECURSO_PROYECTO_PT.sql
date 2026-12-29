--------------------------------------------------------
--  DDL for View VW_AVANCE_RECURSO_PROYECTO_PT
--------------------------------------------------------

  CREATE OR REPLACE FORCE NONEDITIONABLE VIEW "SPDD"."VW_AVANCE_RECURSO_PROYECTO_PT" ("ID_GEO_UBIC", "ID_PDD", "NOMB_PDD", "ID_PDL", "NOMB_PDL", "RECURSOS_EJECUTADOS", "ID_UBICACION", "ID_ACTIVIDAD", "NOM_ACTIVIDAD", "ID_PROYECTO", "COD_PILAR", "NOM_PILAR", "COD_PROYECTO", "NOM_PROYECTO", "URL_EBI", "CODIGO_ENTIDAD", "NOM_ENTIDAD", "COD_SECTOR", "NOM_SECTOR", "COD_DEPARTAMENTO", "NOMB_DEPARTAMENTO", "COD_MUNICIPIO", "NOMB_MUNICIPIO", "COD_DISTRITO", "NOMB_DISTRITO", "COD_LOCALIDAD", "NOMB_LOCALIDAD", "COD_UPZ", "NOMB_UPZ", "COD_UPR", "NOMB_UPR", "COD_NIVEL_1", "NIVEL_1", "COD_NIVEL_2", "NIVEL_2", "COD_NIVEL_3", "NIVEL_3", "COD_NIVEL_4", "NIVEL_4", "COD_NIVEL_5", "NIVEL_5", "COD_NIVEL_6", "NIVEL_6", "COD_NIVEL_7", "NIVEL_7", "PROY_ESTRATEGICO", "META_RESULTADO", "META_PRODUCTO", "VIGENCIA", "SECTORES_ADMIN", "ID_EQUIPAMIENTO", "EQUIPAMIENTO", "ID_CONDICION_POBLACIONAL", "CONDICION_POBLACIONAL", "ID_GRUPO_ETARIO", "GRUPO_ETARIO", "ID_POLITICA_PUBLICA", "POLITICA_PUBLICA", "ID_PLAN_EJECUCION", "PLAN_EJECUCION", "ID_TEMA", "TEMAS_TRANSVERSALES", "ID_PROY_INVERSION", "PROY_INVERSION", "YEAR_INICIO", "YEAR_FINAL", "AVANCE_PLAN_UBICACION", "NOMB_UBICACION", "DIRECCION_UBICACION", "NOMB_BARRIO", "NOMB_VEREDA", "GEOMETRIA") AS SELECT DISTINCT /*+ RULE */
    ------------------------------------------------------------------------------------------
    -- VERSION   AUTOR    FECHA       MOTIVO
    ------------------------------------------------------------------------------------------
    -- 1.0.0.0   RCOSTA   07/04/2021  0. Obtener la información que debe ser visualizada
    --                                   en el Visor Ciudadano.
    -- 1.0.1.0   RCOSTA   21/12/2021  1. Ajustes Filtro del Visor.
    ------------------------------------------------------------------------------------------
    UBI_PT.OBJECTID                                                                              AS ID_GEO_UBIC,
    PDD.ID_PLAN_DESARROLLO                                                                       AS ID_PDD,
    PDD.ID_PLAN_DESARROLLO || '-' || SUBSTR(PDD.NOMBRE_PLAN, 1, 75)                              AS NOMB_PDD,
    PDL.CONSECUTIVO                                                                              AS ID_PDL,
    CASE WHEN PDL.NOMBRE_PLAN IS NOT NULL THEN PDL.CONSECUTIVO || '-' || PDL.NOMBRE_PLAN END   AS NOMB_PDL,
    --PRE.EJECUCION_VIGENCIA                                                                       AS RECURSOS_PRESUPUESTO,
    (SELECT VIG.RECURSOS
     FROM SPDD_PA_ACT_UBI_SEG_MAG_VIG VIG, SPDD_PA_ACT_UBI_SEG_MAG MAG
     WHERE MAG.ID_PA_UBICACION = UBI.ID_PA_UBICACION
         AND VIG.ID_UBI_SEG = MAG.ID_UBI_SEG
         AND ROWNUM = 1)                                                                         AS RECURSOS_EJECUTADOS,
    UBI.ID_PA_UBICACION                                                                          AS ID_UBICACION,
    PROY_ACTI.ID_ACTIVIDAD                                                                       AS ID_ACTIVIDAD,
    SUBSTR(
        PROY_ACTI.PROCESO || ' ' || PROY_ACTI.MAGNITUD || ' ' ||
        (SELECT RESULTADO
         FROM SPDD_ARGUMENTO_LISTA_SIMPLE
         WHERE ID_ARGUMENTO=PROY_ACTI.ID_LS_UNIDAD_MEDIDA) || ' ' ||
         PROY_ACTI.DESCRIPCION, 1, 2000)                                                         AS NOM_ACTIVIDAD,
    PROY.ID_PROY_INVERSION                                                                       AS ID_PROYECTO,
    1                                                                                            AS COD_PILAR,
    'Fortalecimiento seguridad ciudadana'                                                        AS NOM_PILAR,
    PROY.CODIGO                                                                                  AS COD_PROYECTO,
    PROY.CODIGO || '-' || PROY.NOMBRE                                                            AS NOM_PROYECTO,
    'www.sdp.gov.co/ficha-ebi'                                                                   AS URL_EBI,
    PROY.CODIGO_ENTIDAD                                                                          AS CODIGO_ENTIDAD,
    REP_ENTIDAD.CODIGO_DISTRITAL || '-' || REP_ENTIDAD.NOMBRE                                    AS NOM_ENTIDAD,
    SECTOR.CODIGO_SECTOR                                                                         AS COD_SECTOR,
    SECTOR.DESCRIPCION                                                                           AS NOM_SECTOR,
    DET_DEP_PT.COD_DEPARTAMENTO,
    DET_DEP_PT.NOM_DEPARTAMENTO                                                                  AS NOMB_DEPARTAMENTO,
    DET_DEP_PT.COD_MUNICIPIO,
    DET_DEP_PT.NOM_MUNICIPIO                                                                     AS NOMB_MUNICIPIO,
    11001                                                                                        AS COD_DISTRITO,
    'BOGOTA D.C.'                                                                                AS NOMB_DISTRITO,
    DET_LOC_PT.COD_LOCALIDAD,
    CASE
        WHEN DET_LOC_PT.NOM_LOCALIDAD IS NOT NULL THEN
            DET_LOC_PT.COD_LOCALIDAD || '-' ||
                SUBSTR(DET_LOC_PT.NOM_LOCALIDAD, INSTR(DET_LOC_PT.NOM_LOCALIDAD, '-')+1)
    END                                                                                          AS NOMB_LOCALIDAD,
    DET_LOC_PT.COD_UPZ,
    DET_LOC_PT.NOM_UPZ                                                                           AS NOMB_UPZ,
    DET_LOC_PT.COD_UPR,
    DET_LOC_PT.NOM_UPR                                                                           AS NOMB_UPR,
    DECODE(PDD_NIVEL.COD_NIVEL, 1, 1, NULL)                                                      AS COD_NIVEL_1,
    DECODE(PDD_NIVEL.COD_NIVEL, 1, PDD_NIVEL.DESCRIPCION, NULL)                                  AS NIVEL_1,
    DECODE(PDD_NIVEL.COD_NIVEL, 2, 2, NULL)                                                      AS COD_NIVEL_2,
    DECODE(PDD_NIVEL.COD_NIVEL, 2, PDD_NIVEL.DESCRIPCION, NULL)                                  AS NIVEL_2,
    DECODE(PDD_NIVEL.COD_NIVEL, 3, 3, NULL)                                                      AS COD_NIVEL_3,
    DECODE(PDD_NIVEL.COD_NIVEL, 3, PDD_NIVEL.DESCRIPCION, NULL)                                  AS NIVEL_3,
    DECODE(PDD_NIVEL.COD_NIVEL, 4, 4, NULL)                                                      AS COD_NIVEL_4,
    DECODE(PDD_NIVEL.COD_NIVEL, 4, PDD_NIVEL.DESCRIPCION, NULL)                                  AS NIVEL_4,
    DECODE(PDD_NIVEL.COD_NIVEL, 5, 5, NULL)                                                      AS COD_NIVEL_5,
    DECODE(PDD_NIVEL.COD_NIVEL, 5, PDD_NIVEL.DESCRIPCION, NULL)                                  AS NIVEL_5,
    DECODE(PDD_NIVEL.COD_NIVEL, 6, 6, NULL)                                                      AS COD_NIVEL_6,
    DECODE(PDD_NIVEL.COD_NIVEL, 6, PDD_NIVEL.DESCRIPCION, NULL)                                  AS NIVEL_6,
    DECODE(PDD_NIVEL.COD_NIVEL, 7, 7, NULL)                                                      AS COD_NIVEL_7,
    DECODE(PDD_NIVEL.COD_NIVEL, 7, PDD_NIVEL.DESCRIPCION, NULL)                                  AS NIVEL_7,
    NIVEL_ATRIBUTO.DENOMINACION                                                                  AS PROY_ESTRATEGICO,
    META_RESULTADO.ID_META_RESULTADO || '-' ||
      (SELECT VERBO.RESULTADO
       FROM SPDD_ARGUMENTO_LISTA_SIMPLE VERBO
       WHERE VERBO.ID_ARGUMENTO = META_RESULTADO.ID_LS_VERBO) || ',' || META_RESULTADO.MAGNITUD || ',' ||
      (SELECT RESULTADO
       FROM SPDD_ARGUMENTO_LISTA_SIMPLE
       WHERE ID_ARGUMENTO = META_RESULTADO.ID_LS_UNIDAD_MEDIDA) || ',' ||
      META_RESULTADO.COMPLEMENTO                                                                 AS META_RESULTADO,
    META_PRODUCTO.ID_META_PRODUCTO || '-' ||
    (SELECT RESULTADO
     FROM SPDD_ARGUMENTO_LISTA_SIMPLE
     WHERE ID_ARGUMENTO=META_PRODUCTO.ID_LS_VERBO) || ',' || META_PRODUCTO.MAGNITUD || ',' ||
    (SELECT RESULTADO
     FROM SPDD_ARGUMENTO_LISTA_SIMPLE
     WHERE ID_ARGUMENTO=META_PRODUCTO.ID_LS_UNIDAD_MEDIDA) || ',' || META_PRODUCTO.COMPLEMENTO   AS META_PRODUCTO,
    (SELECT ARGUMENTO FROM SPDD_PARAMETRO_GENERAL WHERE NOMBRE = 'ANIO_VIGENTE')                 AS VIGENCIA,
    SECTOR.DESCRIPCION                                                                           AS SECTORES_ADMIN,
    EQUIPAMENTO.ID_EQUIPAMENTO                                                                   AS ID_EQUIPAMIENTO,
    EQUIPAMENTO.NOMBRE                                                                           AS EQUIPAMIENTO,
    ETNICO.ID_LS_ETNICO                                                                          AS ID_CONDICION_POBLACIONAL,
    (SELECT RESULTADO
     FROM SPDD_ARGUMENTO_LISTA_SIMPLE
     WHERE ID_ARGUMENTO = ETNICO.ID_LS_ETNICO)                                                   AS CONDICION_POBLACIONAL,
    POBLA.ID_LS_ETARIO                                                                           AS ID_GRUPO_ETARIO,
    (SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = POBLA.ID_LS_ETARIO)  AS GRUPO_ETARIO,
    POLITICA.COD_POLITICA                                                                        AS ID_POLITICA_PUBLICA,
    POLITICA.POLITICA                                                                            AS POLITICA_PUBLICA,
    POT.CODIGO_POT                                                                               AS ID_PLAN_EJECUCION,
    POT.CODIGO_POT || ' - ' || POT.ACTO_ADMINISTRATIVO                                           AS PLAN_EJECUCION,
    TEMA.ID_TEMA                                                                                 AS ID_TEMA,
    TEMA.DESCRIPCION                                                                             AS TEMAS_TRANSVERSALES,
    PROY.CODIGO                                                                                  AS ID_PROY_INVERSION,
    PROY.NOMBRE                                                                                  AS PROY_INVERSION,
    PDD.YEAR_INICIO,
    PDD.YEAR_FINAL,
    (SELECT sum(DESA.RECURSOS) FROM SPDD_PA_ACT_UBI_DESAGREGACION DESA
	INNER JOIN SPDD_PA_ACT_UBI_DESAGREGA_ANUA ANUA ON ANUA.ID_DESAGREGA = DESA.ID_DESAGREGA 
	INNER JOIN SPDD_PA_ACT_UBICACION UBI2 ON UBI2.ID_PA_UBICACION = ANUA.ID_PA_UBICACION
	WHERE 
	DESA.VIGENCIA = (SELECT M.ARGUMENTO FROM SPDD_PARAMETRO_GENERAL M WHERE M.NOMBRE = 'ANIO_VIGENTE') 
	AND ANUA.VIGENCIA = (SELECT M.ARGUMENTO FROM SPDD_PARAMETRO_GENERAL M WHERE M.NOMBRE = 'ANIO_VIGENTE') 
	AND UBI2.ID_PA_UBICACION = UBI.ID_PA_UBICACION)                                               AS AVANCE_PLAN_UBICACION,
    UBI.NOMBRE                                                                                   AS NOMB_UBICACION,
    UBI.DIRECCION                                                                                AS DIRECCION_UBICACION,
    DET_LOC_PT.NOM_BARRIO                                                                        AS NOMB_BARRIO,
    DET_LOC_PT.NOM_VEREDA                                                                        AS NOMB_VEREDA,
    'PUNTO'                                                                                      AS GEOMETRIA
FROM SPDD_BP_PROYECTO_INVERSION PROY
    INNER JOIN SPDD_PDD PDD ON PDD.ID_PLAN_DESARROLLO = PROY.ID_PLAN_DESARROLLO
    LEFT JOIN SPDD_PDL PDL ON PDL.ID_PLAN_LOCAL = PROY.ID_PLAN_LOCAL
    INNER JOIN SPDD_BP_PROY_INV_ESPECIF PROYESP ON PROYESP.ID_PROY_INVERSION = PROY.ID_PROY_INVERSION
    INNER JOIN SPDD_BP_PROY_INV_META_PLAN PROY_METAPLAN
               ON PROY_METAPLAN.ID_PROY_OBJ_ESPECIF = PROYESP.ID_PROY_OBJ_ESPECIF
    INNER JOIN SPDD_BP_PROY_INV_PRODUCTO PROY_PROD ON PROY_PROD.ID_PROY_META_PLAN = PROY_METAPLAN.ID_PROY_META_PLAN
    INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD PROY_ACTI ON PROY_ACTI.ID_PRODUCTO = PROY_PROD.ID_PRODUCTO
    INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA ACT_ASO ON ACT_ASO.ID_ACTIVIDAD = PROY_ACTI.ID_ACTIVIDAD
    INNER JOIN SPDD_PA_ACT_UBICACION UBI ON UBI.ID_PA_ACTIVIDAD = ACT_ASO.ID_PA_ACTIVIDAD
    INNER JOIN SPDD_REPORTE_ENTIDAD REP_ENTIDAD ON REP_ENTIDAD.CODIGO_DISTRITAL = PROY.CODIGO_ENTIDAD
    INNER JOIN SPDD_REPORTE_SECTOR SECTOR ON SECTOR.CODIGO_SECTOR = REP_ENTIDAD.CODIGO_SECTOR
    INNER JOIN SPDD_PDD_META_PRODUCTO META_PRODUCTO ON META_PRODUCTO.ID_META_PRODUCTO = UBI.ID_META_PLAN
    INNER JOIN SPDD_PDD_META_RESULTADO META_RESULTADO
              ON META_RESULTADO.ID_META_RESULTADO = META_PRODUCTO.ID_META_RESULTADO
    INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO NIVEL_ATRIBUTO
              ON NIVEL_ATRIBUTO.ID_ATRIBUTO = META_RESULTADO.ID_PROY_ESTRATEGICO
    INNER JOIN SPDD_PDD_NIVEL PDD_NIVEL ON PDD_NIVEL.ID_PDD_NIVEL = NIVEL_ATRIBUTO.ID_PDD_NIVEL
    LEFT JOIN SPDD_PA_ACT_UBI_EQUIPAMENTO UBI_EQUIPAMENTO ON UBI_EQUIPAMENTO.ID_PA_UBICACION = UBI.ID_PA_UBICACION
    LEFT JOIN SPDD_EQUIPAMENTO EQUIPAMENTO ON EQUIPAMENTO.ID_EQUIPAMENTO = UBI_EQUIPAMENTO.ID_EQUIPAMENTO
    INNER JOIN SPDD_GEO_UBICACION_PT_ACT_TX UBI_PT_TX ON UBI_PT_TX.COD_ACTIVITY = UBI.ID_PA_UBICACION
    INNER JOIN SPDD_GEO_UBICACION_PT_EVW UBI_PT ON UBI_PT.OBJECTID = UBI_PT_TX.COD_UBICACION
    LEFT JOIN SPDD_UBI_DETALLE_DEPARTAMEN_PT DET_DEP_PT ON DET_DEP_PT.ID_UBIC_PT_TX = UBI_PT_TX.ID_UBIC_PT_TX
    LEFT JOIN SPDD_UBI_DETALLE_LOCALIDAD_PT DET_LOC_PT ON DET_LOC_PT.ID_UBIC_PT_TX = UBI_PT_TX.ID_UBIC_PT_TX
    --LEFT JOIN SPDD_INFORMACION_PRESUPUESTAL PRE ON PRE.ID_PLAN_DESARROLLO = PDD.ID_PLAN_DESARROLLO
    --        AND PRE.CODIGO_PROYECTO = PROY.CODIGO AND PRE.CODIGO_DISTRITAL = PROY.CODIGO_ENTIDAD
    LEFT JOIN SPDD_PA_ACT_UBI_ETARIO UBI_ETARIO ON UBI_ETARIO.ID_PA_UBICACION = UBI.ID_PA_UBICACION
    LEFT JOIN SPDD_BP_PROY_INV_POBLACION POBLA ON POBLA.ID_POBLACION = UBI_ETARIO.ID_POBLACION
    LEFT JOIN SPDD_PA_ACT_UBI_ETARIO_GRUPO ETARIO_GRUPO ON ETARIO_GRUPO.ID_UBI_ETARIO = UBI_ETARIO.ID_UBI_ETARIO
    LEFT JOIN SPDD_BP_PROY_INV_ETNICO ETNICO ON ETNICO.ID_ETNICO = ETARIO_GRUPO.ID_ETNICO
    LEFT JOIN SPDD_PDD_POLITICA_PUBLICA POLITICA ON POLITICA.ID_PLAN_DESARROLLO = PDD.ID_PLAN_DESARROLLO
    LEFT JOIN SPDD_PA_ACT_UBI_TRANSV UBI_TRANV ON UBI_TRANV.ID_PA_UBICACION = UBI.ID_PA_UBICACION
    LEFT JOIN SPDD_PDD_SUBTEMA_TRANSVERSAL SUBTRANV ON UBI_TRANV.ID_SUBTEMA = SUBTRANV.ID_SUBTEMA
    LEFT JOIN SPDD_PDD_TEMA_TRANSVERSAL TEMA ON TEMA.ID_TEMA = SUBTRANV.ID_TEMA
    LEFT JOIN SPDD_BP_PROY_INV_OBRA_POT A ON A.ID_PROY_INVERSION = PROY.ID_PROY_INVERSION
    LEFT JOIN SPDD_POT_OBRA OBRA ON OBRA.ID_OBRA_PROY_POT = A.ID_OBRA_PROY_POT
    LEFT JOIN SPDD_POT_NIVEL NIVEL ON NIVEL.ID_NIVEL_POT = OBRA.ID_NIVEL_POT
    LEFT JOIN SPDD_POT_RAMA RAMA ON RAMA.ID_RAMA_POT = NIVEL.ID_RAMA_POT
    LEFT JOIN SPDD_POT POT ON POT.ID_POT = RAMA.ID_POT
  GRANT SELECT ON "SPDD"."VW_AVANCE_RECURSO_PROYECTO_PT" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."VW_AVANCE_RECURSO_PROYECTO_PT" TO "SPDD_CONSULTA"
