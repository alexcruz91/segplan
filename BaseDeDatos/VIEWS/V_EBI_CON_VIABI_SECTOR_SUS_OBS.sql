--------------------------------------------------------
--  DDL for View V_EBI_CON_VIABI_SECTOR_SUS_OBS
--------------------------------------------------------

  CREATE OR REPLACE FORCE NONEDITIONABLE VIEW "SPDD"."V_EBI_CON_VIABI_SECTOR_SUS_OBS" ("ID_PROY_INVERSION", "CODIGO", "VERSION", "CODIGO_ENTIDAD", "SUSTENTACION", "OBSERVACION_VIABILIDAD") AS select 
PRO.ID_PROY_INVERSION,
      PRO.codigo,
      PRO.version,
      PRO.codigo_entidad,
      piv.sustentacion,
      piv.observacion as observacion_viabilidad
from 
 SPDD_BP_PROYECTO_INVERSION PRO,
SPDD_BP_PROY_INV_VIABILIDAD piv
where pro.id_proy_inversion = piv.id_proy_inversion
AND pro.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO')
and (piv.es_cabeza_sector Is Null OR piv.es_cabeza_sector=1)
  GRANT SELECT ON "SPDD"."V_EBI_CON_VIABI_SECTOR_SUS_OBS" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_EBI_CON_VIABI_SECTOR_SUS_OBS" TO "SPDD_CONSULTA"
  GRANT DELETE ON "SPDD"."V_EBI_CON_VIABI_SECTOR_SUS_OBS" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."V_EBI_CON_VIABI_SECTOR_SUS_OBS" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."V_EBI_CON_VIABI_SECTOR_SUS_OBS" TO "SPDD_ADMIN"
