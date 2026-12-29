CREATE OR REPLACE  VIEW "SPDD"."V_EBI_ENFOQUE_GENERO" AS 
  select 
pi.ID_PROY_INVERSION,
pi.codigo,
pi.version,
pi.codigo_entidad,
pi.enfoque_genero as enfoque_genero
from SPDD_BP_PROYECTO_INVERSION pi
where pi.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO');