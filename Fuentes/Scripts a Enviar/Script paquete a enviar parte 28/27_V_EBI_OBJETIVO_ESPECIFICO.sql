CREATE OR REPLACE VIEW "SPDD"."V_EBI_OBJETIVO_ESPECIFICO" AS 
  select pi.id_proy_inversion,
pi.codigo,
pi.version,
pi.codigo_entidad,
pie.ESPECIFICO as objetivo_especifico
FROM SPDD_BP_PROYECTO_INVERSION pi,
SPDD_BP_PROY_INV_ESPECIF pie
WHERE 
pi.id_proy_inversion = pie.id_proy_inversion
and pi.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO')
order by pie.ESPECIFICO
;