--------------------------------------------------------
--  DDL for View V_SPDD_CO_PROYECTO_ACTIVIDAD
--------------------------------------------------------

  CREATE OR REPLACE FORCE EDITIONABLE VIEW "SPDD"."V_SPDD_CO_PROYECTO_ACTIVIDAD" ("UNIDAD_EJECUTORA", "CODIGO_ENTIDAD", "VIGENCIA", "CODIGO_PROYECTO", "CODIGO_INTERNO", "CODIGO_PD", "NOMBRE_PD", "CLASIF_PPTAL", "NOMBRE_PROYECTO", "CODIGO_ACTIVIDAD", "DESCRIPCION_ACTIVIDAD", "ESTADO", "VERSION") AS SELECT DISTINCT pr.unidad_ejecutora
      ,pr.codigo_distrital codigo_entidad
      ,pr.year vigencia
      ,pr.codigo_proyecto
      ,0 codigo_interno
      ,pr.id_plan_desarrollo codigo_pd
      ,pdd.nombre_plan nombre_pd
      ,pr.codigo_clasif_presupuestal clasif_pptal
      ,py.nombre nombre_proyecto
      ,py_dcro.codigo codigo_actividad
      ,py_dcro.descripcion descripcion_actividad
      ,ls_etarea.argumento estado
      ,py.version
FROM   spdd_informacion_presupuestal pr -- informacion presupuestal
      ,spdd_bp_proyecto_inversion py -- proyecto
      ,spdd_pdd pdd -- plan de desarrollo
      ,spdd_entidad ent -- entidad
      ,spdd_banco_de_proyectos bpy -- banco proyectos
      ,spdd_pa_cronograma py_cro -- cronograma-proyecto
      ,spdd_pa_cronograma_tarea py_dcro -- tarea-cronograma-proyecto
      ,spdd.spdd_argumento_lista_simple ls_etarea -- lista simple (estado tarea)
      ,spdd_pa_cronograma_programa py_dcroma -- tarea-cronograma-proyecto-mes-ano
WHERE  pr.codigo_distrital='0120' -- SDP
AND    pr.mes = (SELECT MAX(tmp.mes)
                 FROM  spdd.spdd_informacion_presupuestal tmp
                 WHERE tmp.id_plan_desarrollo = pr.id_plan_desarrollo
                 AND   tmp.year = pr.year
                 AND   tmp.codigo_distrital = pr.codigo_distrital
                 AND   tmp.codigo_proyecto = pr.codigo_proyecto)
AND    py.codigo_entidad=pr.codigo_distrital
AND    py.id_plan_desarrollo=pr.id_plan_desarrollo
AND    py.codigo=pr.codigo_proyecto
AND    py.actualizado=0 -- Py se encuentra en proceso de Actualizacion / Modificacion
AND    pdd.id_plan_desarrollo=py.id_plan_desarrollo
AND    ent.codigo_entidad=py.codigo_entidad
AND    bpy.id_banco_proyecto=ent.id_banco_proyecto
AND    py_cro.id_proy_inversion=py.id_proy_inversion
--AND    py_cro.vigencia=pr.year
AND    py_dcro.id_pa_cronograma=py_cro.id_pa_cronograma
AND    py_dcro.id_tarea_padre is null -- 1er nivel
AND    py_dcro.id_ls_estado_tarea=ls_etarea.id_argumento
AND    py_dcroma.id_tarea=py_dcro.id_tarea
AND    py_dcroma.vigencia=pr.year
  GRANT SELECT ON "SPDD"."V_SPDD_CO_PROYECTO_ACTIVIDAD" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_SPDD_CO_PROYECTO_ACTIVIDAD" TO "SPDD_CONSULTA"
  GRANT SELECT ON "SPDD"."V_SPDD_CO_PROYECTO_ACTIVIDAD" TO "SP_SISCO_CONSULTA"
