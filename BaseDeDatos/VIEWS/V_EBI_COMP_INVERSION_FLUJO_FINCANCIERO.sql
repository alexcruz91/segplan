--------------------------------------------------------
--  DDL for View V_EBI_COMP_INVERSION_FLUJO_FINCANCIERO
--------------------------------------------------------

  CREATE OR REPLACE FORCE NONEDITIONABLE VIEW "SPDD"."V_EBI_COMP_INVERSION_FLUJO_FINCANCIERO" ("ID_PROY_INVERSION", "CODIGO", "VERSION", "CODIGO_ENTIDAD", "COMP_INVERSION_FLUJO_FINANCIERO") AS select 
pi.id_proy_inversion,
pi.codigo,
pi.version,
pi.codigo_entidad,
(pia.PROCESO||'-'||
pia.MAGNITUD||'-'||
LISTAUNIDAD.RESULTADO||'-'||
pia.DESCRIPCION ) ||' '||
(
    SELECT LISTAGG(' vigencia:'||pif.Vigencia||'  Valor:'||pif.valor, ', ') WITHIN GROUP (ORDER BY pif.Vigencia) AS description
    FROM SPDD_BP_PROY_INV_FLUJO pif
    where pif.id_componente_inv= pic.id_componente_inv
    GROUP BY id_componente_inv
) as comp_inversion_flujo_financiero
from 
SPDD_BP_PROY_INV_COMPONENTE pic,
SPDD_BP_PROYECTO_INVERSION pi,
SPDD_BP_PROY_INV_ACTIVIDAD pia,
SPDD_ARGUMENTO_LISTA_SIMPLE LISTAUNIDAD
where  pi.id_proy_inversion = pic.id_proy_inversion
and pia.id_actividad = pic.id_actividad
and LISTAUNIDAD.ID_ARGUMENTO = pia.ID_LS_UNIDAD_MEDIDA
AND PI.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO')
  GRANT SELECT ON "SPDD"."V_EBI_COMP_INVERSION_FLUJO_FINCANCIERO" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_EBI_COMP_INVERSION_FLUJO_FINCANCIERO" TO "SPDD_CONSULTA"
  GRANT DELETE ON "SPDD"."V_EBI_COMP_INVERSION_FLUJO_FINCANCIERO" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."V_EBI_COMP_INVERSION_FLUJO_FINCANCIERO" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."V_EBI_COMP_INVERSION_FLUJO_FINCANCIERO" TO "SPDD_ADMIN"
