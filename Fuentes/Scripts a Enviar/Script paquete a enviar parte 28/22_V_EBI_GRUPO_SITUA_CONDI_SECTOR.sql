CREATE OR REPLACE VIEW "SPDD"."V_EBI_GRUPO_SITUA_CONDI_SECTOR" AS 
  SELECT
pip.ID_PROY_INVERSION,
pi.codigo,
pi.version,
pi.codigo_entidad,
als.RESULTADO||' '||pie.numero||' '||pie.descripcion AS grupos_condicion_sectores
FROM 
SPDD_ARGUMENTO_LISTA_SIMPLE als,
SPDD_BP_PROY_INV_POBLACION pip,
SPDD_BP_PROYECTO_INVERSION pi,
SPDD_BP_PROY_INV_ETNICO PIE
where 
pip.ID_LS_ETARIO  = als.ID_ARGUMENTO
and pi.id_proy_inversion = pip.ID_PROY_INVERSION
and pi.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO')
AND pie.id_poblacion = pip.id_poblacion
;