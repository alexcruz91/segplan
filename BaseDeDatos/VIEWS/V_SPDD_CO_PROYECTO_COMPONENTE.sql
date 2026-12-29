--------------------------------------------------------
--  DDL for View V_SPDD_CO_PROYECTO_COMPONENTE
--------------------------------------------------------

  CREATE OR REPLACE FORCE EDITIONABLE VIEW "SPDD"."V_SPDD_CO_PROYECTO_COMPONENTE" ("CODIGO_BANCO", "CODIGO_ENTIDAD", "CODIGO_PROYECTO", "VERSION", "CONSECUTIVO_COMPONENTE", "CODIGO_COMPONENTE", "DESC_COMPONENTE", "ANO", "VALOR", "CODIGO_INTERNO_META") AS SELECT ent.id_banco_proyecto codigo_banco
      ,pr.codigo_distrital codigo_entidad
      ,pr.codigo_proyecto
      ,py.version
      ,py_co.id_ls_insumo consecutivo_componente
      ,TO_NUMBER(ls_insumo.argumento) codigo_componente
      ,ls_insumo.resultado desc_componente
      ,py_dco.vigencia ano
      ,0 valor
      ,py_ac.consecutivo codigo_interno_meta
FROM   spdd_informacion_presupuestal pr -- informacion presupuestal
      ,spdd_bp_proyecto_inversion py -- proyecto
      ,spdd_entidad ent -- entidad
      ,spdd_banco_de_proyectos bpy -- banco proyecto
      ,spdd_bp_proy_inv_especif py_oe -- objetivo especifico-proyecto
      ,spdd_bp_proy_inv_meta_plan py_mp -- meta plan-objetivo especifico-proyecto
      ,spdd_bp_proy_inv_producto py_pd -- producto-meta plan-proyecto
      ,spdd_bp_proy_inv_actividad py_ac -- actividad-producto-proyecto
      ,spdd_bp_proy_inv_componente py_co -- componente-actividad-producto-proyecto
      ,spdd.spdd_argumento_lista_simple ls_insumo -- lista simple (insumo)
      ,spdd_bp_proy_inv_flujo py_dco --detalle componente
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
AND    py_co.id_proy_inversion=py.id_proy_inversion
AND    py_co.id_producto=py_ac.id_producto
AND    py_co.id_actividad=py_ac.id_actividad
AND    ls_insumo.id_argumento=py_co.id_ls_insumo
AND    py_dco.id_componente_inv=py_co.id_componente_inv
AND    py_dco.vigencia=pr.year
  GRANT SELECT ON "SPDD"."V_SPDD_CO_PROYECTO_COMPONENTE" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_SPDD_CO_PROYECTO_COMPONENTE" TO "SPDD_CONSULTA"
  GRANT SELECT ON "SPDD"."V_SPDD_CO_PROYECTO_COMPONENTE" TO "SP_SISCO_CONSULTA"
