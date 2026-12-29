--------------------------------------------------------
--  DDL for View V_EBI_APORTES
--------------------------------------------------------

  CREATE OR REPLACE FORCE NONEDITIONABLE VIEW "SPDD"."V_EBI_APORTES" ("ID_PROY_INVERSION", "CODIGO", "VERSION", "CODIGO_ENTIDAD", "APORTES") AS select 
pi.id_proy_inversion,
pi.codigo,
pi.version,
pi.codigo_entidad,
'Consecutivo: '||ac.consecutivo||' Aporte Ciudadano: '||pi.aporte_ciudadano||' Eje: '||eje.eje||' Programa: '|| prog.programa||' Fuente: '||ac.fuente as aportes 
from 
spdd_BP_proy_inv_aporte pia,
SPDD_BP_PROYECTO_INVERSION pi,
SPDD_BP_APORTE_CIUDADANO  ac,
V_REPORTE_PROYECTO_NIVEL_1_PDD eje,
V_REPORTE_PROYECTO_NIVEL_2_PDD prog,
SPDD_BP_PROY_INV_ATRIB_PDD piap
where pi.id_proy_inversion = pia.id_proy_inversion
and ac.id_aporte = pia.id_aporte
and eje.ID_ATRIBUTO = piap.ID_ATRIBUTO
and piap.ID_PROY_INVERSION = pi.ID_PROY_INVERSION 
and prog.ID_PROGRAMA = eje.ID_ATRIBUTO
and ac.fuente is not null
and ac.id_nivel_pdd is not NULL
AND PI.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO')

   COMMENT ON TABLE "SPDD"."V_EBI_APORTES"  IS 'Vista que trae la información de los aportes ciudadanos'
  GRANT SELECT ON "SPDD"."V_EBI_APORTES" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_EBI_APORTES" TO "SPDD_CONSULTA"
  GRANT DELETE ON "SPDD"."V_EBI_APORTES" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."V_EBI_APORTES" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."V_EBI_APORTES" TO "SPDD_ADMIN"
