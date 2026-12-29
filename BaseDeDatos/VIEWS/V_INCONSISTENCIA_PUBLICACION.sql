--------------------------------------------------------
--  DDL for View V_INCONSISTENCIA_PUBLICACION
--------------------------------------------------------

  CREATE OR REPLACE FORCE NONEDITIONABLE VIEW "SPDD"."V_INCONSISTENCIA_PUBLICACION" ("MODULO", "SUBMODULO", "TIPO", "STRINGTIPO", "STRINGLSESTADOINC", "STRINGBLOQUEANTE", "BLOQUEANTE", "CONSECUTIVO", "DESCRIPCION", "VIGENCIA", "ID_PROY_INVERSION", "CODIGO_ENTIDAD", "ID_PLAN_DESARROLLO", "IDLSESTADOINC") AS SELECT
    spdd_pa_inconsistencia.modulo,
    spdd_pa_inconsistencia.submodulo,
    spdd_pa_inconsistencia.tipo,
    CASE spdd_pa_inconsistencia.tipo
    WHEN 0 THEN '	Inconsistencia'
    ELSE 'Alerta'
    END stringTipo,
    spdd_argumento_lista_simple.resultado stringLsEstadoInc,
    CASE spdd_pa_inconsistencia.bloqueante
        WHEN 1 THEN 'Si'
    ELSE 'No'
    END stringbloqueante,
    spdd_pa_inconsistencia.bloqueante bloqueante,
    spdd_pa_inconsistencia.consecutivo,
    spdd_pa_inconsistencia.descripcion,
    spdd_pa_inconsistencia.vigencia,
    spdd_pa_inconsistencia.id_proy_inversion,
    SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD,
    SPDD_PDD.ID_PLAN_DESARROLLO,
    spdd_pa_inconsistencia.ID_LS_ESTADO_INC idLsEstadoInc
FROM
    spdd_pa_inconsistencia
    INNER JOIN SPDD_BP_PROYECTO_INVERSION
    ON SPDD_BP_PROYECTO_INVERSION.ID_PROY_INVERSION = spdd_pa_inconsistencia.ID_PROY_INVERSION
    INNER JOIN SPDD_PDD
    ON SPDD_PDD.ID_PLAN_DESARROLLO = SPDD_BP_PROYECTO_INVERSION.ID_PLAN_DESARROLLO
    INNER JOIN SPDD_REPORTE_ENTIDAD
    ON SPDD_REPORTE_ENTIDAD.CODIGO_DISTRITAL = SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD
    INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE
    ON SPDD_ARGUMENTO_LISTA_SIMPLE.ID_ARGUMENTO = spdd_pa_inconsistencia.ID_LS_ESTADO_INC
WHERE  
    spdd_pa_inconsistencia.MOMENTO =1
  GRANT SELECT ON "SPDD"."V_INCONSISTENCIA_PUBLICACION" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_INCONSISTENCIA_PUBLICACION" TO "SPDD_CONSULTA"
