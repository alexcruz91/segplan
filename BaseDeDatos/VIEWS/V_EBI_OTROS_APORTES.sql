--------------------------------------------------------
--  DDL for View V_EBI_OTROS_APORTES
--------------------------------------------------------

  CREATE OR REPLACE FORCE NONEDITIONABLE VIEW "SPDD"."V_EBI_OTROS_APORTES" ("ID_PROY_INVERSION", "CODIGO", "VERSION", "CODIGO_ENTIDAD", "OTROS_APORTES") AS select 
pi.id_proy_inversion,
pi.codigo,
pi.version,
pi.codigo_entidad,
'Consecutivo: '||ac.consecutivo||' Aporte Ciudadano: '|| ac.ACCION as otros_aportes
from 
spdd_BP_proy_inv_aporte pia,
SPDD_BP_PROYECTO_INVERSION pi,
SPDD_BP_APORTE_CIUDADANO  ac,
SPDD_BP_PROY_INV_ATRIB_PDD piap
where pi.id_proy_inversion = pia.id_proy_inversion
and ac.id_aporte = pia.id_aporte
and piap.ID_PROY_INVERSION = pi.ID_PROY_INVERSION 
and ac.fuente is null
and ac.id_nivel_pdd is null
and pi.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO')
  GRANT SELECT ON "SPDD"."V_EBI_OTROS_APORTES" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_EBI_OTROS_APORTES" TO "SPDD_CONSULTA"
  GRANT DELETE ON "SPDD"."V_EBI_OTROS_APORTES" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."V_EBI_OTROS_APORTES" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."V_EBI_OTROS_APORTES" TO "SPDD_ADMIN"
