CREATE OR REPLACE VIEW "SPDD"."V_EBI_ARCHIVO_RESPALDO_VIABILIDAD"  AS 
  SELECT 
pi.id_proy_inversion,
pi.codigo,
pi.version,
pi.codigo_entidad,
pifr.nombre_archivo||' - '||pifr.realizado||' - '||pifr.fecha as archivos_respaldo
FROM 
SPDD_BP_PROY_INV_FILE_RESP pifr,
SPDD_BP_PROYECTO_INVERSION pi
where pi.id_proy_inversion = pifr.id_proy_inversion
AND PI.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO');