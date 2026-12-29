--------------------------------------------------------
--  DDL for View V_SPDD_CO_PROYECTO_RUBRO_META
--------------------------------------------------------

  CREATE OR REPLACE FORCE EDITIONABLE VIEW "SPDD"."V_SPDD_CO_PROYECTO_RUBRO_META" ("CODIGO_ENTIDAD", "VIGENCIA", "UNIDAD_EJECUTORA", "CODIGO_PD", "CODIGO_PROYECTO", "NOMBRE_PROYECTO", "CODIGO_INTERNO", "CODIGO_BANCO", "VERSION", "FECHA_VERSION", "CODIGO_INTERNO_META", "META", "ESTADO_META", "META_PDD") AS SELECT pr.codigo_distrital codigo_entidad
      ,pr.year vigencia
      ,pr.unidad_ejecutora unidad_ejecutora
      ,pr.id_plan_desarrollo codigo_pd
      ,pr.codigo_proyecto
      ,py.nombre nombre_proyecto
      ,0 codigo_interno
      ,ent.id_banco_proyecto codigo_banco
      ,py.version
      ,py.fecha_version
      ,py_ac.consecutivo codigo_interno_meta
      ,py_ac.proceso||' '||py_ac.magnitud||' '||ls_umedida.resultado||' '||py_ac.descripcion meta
      ,ls_eactividad.argumento estado_meta
      ,(select pdd_m.id_meta_producto||' - '||ls_xverbo.resultado||' '||pdd_m.magnitud||' '||ls_xumedida.resultado||' '||pdd_m.complemento meta_pdd
        from   spdd_pdd_meta_producto pdd_m -- meta plan de desarrollo
              ,spdd_argumento_lista_simple ls_xumedida -- lista simple (unidad de medida)
              ,spdd_argumento_lista_simple ls_xverbo -- lista simple (verbo)
        where  pdd_m.id_meta_producto=py_mp.id_meta_producto
        and    ls_xumedida.id_argumento(+)=pdd_m.id_ls_unidad_medida
        and    ls_xverbo.id_argumento(+)=pdd_m.id_ls_verbo) meta_pdd
FROM   spdd_informacion_presupuestal pr -- informacion presupuestal
      ,spdd_bp_proyecto_inversion py -- proyecto
      ,spdd_entidad ent -- entidad
      ,spdd_banco_de_proyectos bpy -- banco proyecto
      ,spdd_bp_proy_inv_especif py_oe -- objetivo especifico-proyecto
      ,spdd_bp_proy_inv_meta_plan py_mp -- meta plan-objetivo especifico-proyecto
      ,spdd_bp_proy_inv_producto py_pd -- producto-meta plan-proyecto
      ,spdd_bp_proy_inv_actividad py_ac -- actividad-producto-proyecto
      ,spdd.spdd_argumento_lista_simple ls_umedida -- lista simple (unidad de medida)
      ,spdd.spdd_argumento_lista_simple ls_eactividad -- lista simple (Estado actividad)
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
AND    ent.codigo_entidad=py.codigo_entidad
AND    bpy.id_banco_proyecto=ent.id_banco_proyecto             
AND    py_oe.id_proy_inversion=py.id_proy_inversion
AND    py_mp.id_proy_obj_especif=py_oe.id_proy_obj_especif
AND    py_pd.id_proy_meta_plan=py_mp.id_proy_meta_plan
AND    py_ac.id_producto=py_pd.id_producto
AND    ls_umedida.id_argumento=py_ac.id_ls_unidad_medida
AND    ls_eactividad.id_argumento=py_ac.id_ls_estado
  GRANT SELECT ON "SPDD"."V_SPDD_CO_PROYECTO_RUBRO_META" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_SPDD_CO_PROYECTO_RUBRO_META" TO "SPDD_CONSULTA"
  GRANT SELECT ON "SPDD"."V_SPDD_CO_PROYECTO_RUBRO_META" TO "SP_SISCO_CONSULTA"
