--------------------------------------------------------
--  DDL for View V_EBI_RESPO_CONCE_VIABI_SECTOR
--------------------------------------------------------

  CREATE OR REPLACE FORCE NONEDITIONABLE VIEW "SPDD"."V_EBI_RESPO_CONCE_VIABI_SECTOR" ("ID_PROY_INVERSION", "CODIGO", "VERSION", "CODIGO_ENTIDAD", "RESPONSABLE_CONCEPTO") AS select 
PRO.ID_PROY_INVERSION,
      PRO.codigo,
      PRO.version,
      PRO.codigo_entidad,
      'Nombre: '||piv.nombre||' Correo: '||piv.correo||' Teléfono: '|| piv.telefono||' Cargo: '||piv.cargo||' Área: '|| piv.area||' Fecha: '||piv.fecha as responsable_concepto
from 
 SPDD_BP_PROYECTO_INVERSION PRO,
SPDD_BP_PROY_INV_VIABILIDAD piv
where pro.id_proy_inversion = piv.id_proy_inversion
and pro.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO')
and (piv.es_cabeza_sector Is Null OR piv.es_cabeza_sector=1)
  GRANT DELETE ON "SPDD"."V_EBI_RESPO_CONCE_VIABI_SECTOR" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."V_EBI_RESPO_CONCE_VIABI_SECTOR" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."V_EBI_RESPO_CONCE_VIABI_SECTOR" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_EBI_RESPO_CONCE_VIABI_SECTOR" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_EBI_RESPO_CONCE_VIABI_SECTOR" TO "SPDD_CONSULTA"
