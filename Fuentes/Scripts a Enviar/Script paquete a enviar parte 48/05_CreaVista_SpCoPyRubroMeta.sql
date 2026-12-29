-- Creacion Vista SPDD.V_SPDD_CO_PROYECTO_RUBRO_META
CREATE OR REPLACE VIEW SPDD.V_SPDD_CO_PROYECTO_RUBRO_META AS
SELECT pr.codigo_distrital codigo_entidad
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
AND    ent.codigo_entidad=py.codigo_entidad
AND    bpy.id_banco_proyecto=ent.id_banco_proyecto             
AND    py_oe.id_proy_inversion=py.id_proy_inversion
AND    py_mp.id_proy_obj_especif=py_oe.id_proy_obj_especif
AND    py_pd.id_proy_meta_plan=py_mp.id_proy_meta_plan
AND    py_ac.id_producto=py_pd.id_producto
AND    ls_umedida.id_argumento=py_ac.id_ls_unidad_medida
AND    ls_eactividad.id_argumento=py_ac.id_ls_estado;

-- Creacion Sinonimo
CREATE PUBLIC SYNONYM V_SPDD_CO_PROYECTO_RUBRO_META FOR SPDD.V_SPDD_CO_PROYECTO_RUBRO_META;

-- Asignacion de Roles y Permisos
GRANT ALL ON SPDD.V_SPDD_CO_PROYECTO_RUBRO_META TO SPDD_ADMIN;
GRANT SELECT ON V_SPDD_CO_PROYECTO_RUBRO_META TO SPDD_CONSULTA;
