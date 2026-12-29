CREATE OR REPLACE VIEW "SPDD"."V_EBI_FUENTE_FINANCIACION" AS 
  select
pi.id_proy_inversion,
pi.codigo,
pi.version,
pi.codigo_entidad,
als.resultado ||
(
    SELECT LISTAGG(' vigencia:'|| INV.Vigencia||'  monto:'||INV.MONTO, ', ') WITHIN GROUP (ORDER BY INV.VIGENCIA) AS description
    FROM SPDD_BP_PROY_INV_ANUALIZA INV
    where INV.ID_FUENTE = ff.ID_FUENTE
    GROUP BY INV.ID_FUENTE
)
    AS fuente_financiacion
from
SPDD_BP_PROYECTO_INVERSION pi,
SPDD_BP_PROY_INV_FINANCIA ff,
spdd_argumento_lista_simple als
where pi.id_proy_inversion = ff.id_proy_inversion
and als.id_argumento = ff.id_ls_fuente
and pi.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO')
ORDER BY als.resultado;