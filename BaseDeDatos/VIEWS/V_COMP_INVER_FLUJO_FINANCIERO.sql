--------------------------------------------------------
--  DDL for View V_COMP_INVER_FLUJO_FINANCIERO
--------------------------------------------------------

  CREATE OR REPLACE FORCE NONEDITIONABLE VIEW "SPDD"."V_COMP_INVER_FLUJO_FINANCIERO" ("ID_PROY_INVERSION", "CODIGO", "VERSION", "CODIGO_ENTIDAD", "COMP_INVERSION_FLUJO_FINANCIER") AS select 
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
) as comp_inversion_flujo_financier
from 
SPDD_BP_PROY_INV_COMPONENTE pic,
SPDD_BP_PROYECTO_INVERSION pi,
SPDD_BP_PROY_INV_ACTIVIDAD pia,
SPDD_ARGUMENTO_LISTA_SIMPLE LISTAUNIDAD
where  pi.id_proy_inversion = pic.id_proy_inversion
and pia.id_actividad = pic.id_actividad
and LISTAUNIDAD.ID_ARGUMENTO = pia.ID_LS_UNIDAD_MEDIDA

   COMMENT ON TABLE "SPDD"."V_COMP_INVER_FLUJO_FINANCIERO"  IS 'Vista que trae la información del flujo financiero'
  GRANT SELECT ON "SPDD"."V_COMP_INVER_FLUJO_FINANCIERO" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_COMP_INVER_FLUJO_FINANCIERO" TO "SPDD_CONSULTA"
