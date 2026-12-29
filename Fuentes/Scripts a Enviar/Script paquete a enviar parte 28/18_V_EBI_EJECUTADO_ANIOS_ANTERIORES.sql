CREATE OR REPLACE VIEW "SPDD"."V_EBI_EJECUTADO_ANIOS_ANTERIORES" AS 
  SELECT 
PRO.ID_PROY_INVERSION,
pro.codigo,
pro.version,
pro.codigo_entidad,
    LISTAGG(' vigencia:'|| ip.year||'  Valor:'|| ip.recursos_suspendidos, ', ') WITHIN GROUP (ORDER BY pro.codigo,pro.version,pro.codigo_entidad) AS ejecutado_anios_anteriores
FROM SPDD_INFORMACION_PRESUPUESTAL IP,
SPDD_BP_PROYECTO_INVERSION PRO
WHERE pro.codigo = ip.codigo_proyecto
AND pro.id_plan_desarrollo = ip.id_plan_desarrollo
AND pro.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO')
GROUP BY PRO.ID_PROY_INVERSION, pro.codigo, pro.version, pro.codigo_entidad;