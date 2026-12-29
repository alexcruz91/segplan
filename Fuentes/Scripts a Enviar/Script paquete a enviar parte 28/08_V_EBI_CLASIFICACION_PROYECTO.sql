CREATE OR REPLACE VIEW "SPDD"."V_EBI_CLASIFICACION_PROYECTO" AS 
  select pi.id_proy_inversion, 
pi.codigo, 
pi.version,
pi.codigo_entidad,
pd.nombre_plan as plan_de_desarrollo,
eje.eje as eje_estrategico,
prog.programa,
FN_REPORTES_VALORES_CADENA(pi.ID_PROY_INVERSION ,pi.VERSION,3) AS POLITICA_PUBLICA,
FN_REPORTES_VALORES_CADENA(pi.ID_PROY_INVERSION ,pi.VERSION,1) AS POT
from SPDD_BP_PROYECTO_INVERSION pi,
SPDD_PDD pd,
SPDD_BP_PROY_INV_ATRIB_PDD pia,
V_REPORTE_PROYECTO_NIVEL_1_PDD eje,
V_REPORTE_PROYECTO_NIVEL_2_PDD prog
where pi.id_plan_desarrollo  = pd.id_plan_desarrollo
and eje.ID_ATRIBUTO = pia.ID_ATRIBUTO
and pia.ID_PROY_INVERSION = pi.ID_PROY_INVERSION 
and prog.ID_PROGRAMA = eje.ID_ATRIBUTO
AND PI.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO');