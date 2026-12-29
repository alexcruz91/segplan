--------------------------------------------------------
--  DDL for View V_CONPTO_VIABI_ENTIDAD_SUS_OBS
--------------------------------------------------------

  CREATE OR REPLACE FORCE NONEDITIONABLE VIEW "SPDD"."V_CONPTO_VIABI_ENTIDAD_SUS_OBS" ("ID_PROY_INVERSION", "CODIGO", "VERSION", "CODIGO_ENTIDAD", "SUSTENTACION", "OBSERVACION_VIABILIDAD") AS select 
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
and piv.es_cabeza_sector =0

   COMMENT ON TABLE "SPDD"."V_CONPTO_VIABI_ENTIDAD_SUS_OBS"  IS 'Vista que trae la información del concepto de viabilidad'
  GRANT SELECT ON "SPDD"."V_CONPTO_VIABI_ENTIDAD_SUS_OBS" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_CONPTO_VIABI_ENTIDAD_SUS_OBS" TO "SPDD_CONSULTA"
