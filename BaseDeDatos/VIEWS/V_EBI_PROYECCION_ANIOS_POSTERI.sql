--------------------------------------------------------
--  DDL for View V_EBI_PROYECCION_ANIOS_POSTERI
--------------------------------------------------------

  CREATE OR REPLACE FORCE NONEDITIONABLE VIEW "SPDD"."V_EBI_PROYECCION_ANIOS_POSTERI" ("ID_PROY_INVERSION", "CODIGO", "VERSION", "CODIGO_ENTIDAD", "PROYECCION_ANIOS_POSTERIORES") AS select  PRO.ID_PROY_INVERSION,
pro.codigo,
pro.version,  
pro.codigo_entidad,
  LISTAGG(' vigencia:'||pip.year||'  Valor:'||pip.valor, ', ') WITHIN GROUP (ORDER BY pro.codigo,pro.version, pro.codigo_entidad) AS proyeccion_anios_posteriores
from 
 SPDD_BP_PROYECTO_INVERSION PRO, 
SPDD_BP_PROY_INV_POSTERIOR pip
where pro.id_proy_inversion = pip.id_proy_inversion
and pro.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO')
GROUP BY PRO.ID_PROY_INVERSION,  pro.codigo, pro.version, pro.codigo_entidad
  GRANT SELECT ON "SPDD"."V_EBI_PROYECCION_ANIOS_POSTERI" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_EBI_PROYECCION_ANIOS_POSTERI" TO "SPDD_CONSULTA"
  GRANT DELETE ON "SPDD"."V_EBI_PROYECCION_ANIOS_POSTERI" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."V_EBI_PROYECCION_ANIOS_POSTERI" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."V_EBI_PROYECCION_ANIOS_POSTERI" TO "SPDD_ADMIN"
