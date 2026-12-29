CREATE OR REPLACE VIEW "SPDD"."V_EBI_INICIATIVAS" AS 
  select pi.id_proy_inversion,
pi.codigo,
pi.version,
pi.codigo_entidad,
ic.codigo as cod_iniciativa,
'Problemática: '||ic.problematica ||' Alternativa o solución: '||ic.alternativa_solucion||' Radicado: '||ic.numero_rad||' Código: '||ic.codigo as iniciativa
from 
SPDD_BP_PROYECTO_INVERSION pi,
spdd_bp_proy_inv_iniciativa pic,
spdd_bp_iniciativa_ciudadana ic
where pi.id_proy_inversion = pic.id_proy_inversion
and pic.id_iniciativa = ic.id_iniciativa
and pi.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO')
order by ic.problematica, ic.alternativa_solucion,ic.numero_rad,ic.codigo
;