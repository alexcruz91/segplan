CREATE OR REPLACE VIEW "SPDD"."V_BP_INICIATIVA_PROY_INV" AS 
  SELECT
ic."ID_INICIATIVA",ic."CODIGO",ic."FECHA_CODIGO",ic."RADICADO",ic."NUMERO_RAD",ic."FECHA_RAD",ic."ID_LS_ORIGEN",ic."NOMBRE",ic."APLICA_LINEA",ic."ID_PLAN_DESARROLLO",ic."ID_LC_LINEA_INV",ic."PROBLEMATICA",ic."TOTAL_POBLACION",ic."ALTERNATIVA_SOLUCION",ic."NOMBRE_PROP",ic."TELEFONO_PROP",ic."IDENTIFICACION_PROP",ic."EMAIL_PROP",ic."ID_LS_ESTADO_INICIA",ic."OBSERVACION",ic."CODIGO_ENTIDAD",
    pii.id_proy_inversion,
    pi.codigo as codigo_pi
FROM
    spdd_bp_iniciativa_ciudadana   ic
    LEFT JOIN spdd_bp_proy_inv_iniciativa    pii ON pii.id_iniciativa = ic.id_iniciativa
    LEFT JOIN spdd_bp_proyecto_inversion     pi ON pi.id_proy_inversion = pii.id_proy_inversion;