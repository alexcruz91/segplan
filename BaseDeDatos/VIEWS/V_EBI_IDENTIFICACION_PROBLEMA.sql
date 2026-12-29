--------------------------------------------------------
--  DDL for View V_EBI_IDENTIFICACION_PROBLEMA
--------------------------------------------------------

  CREATE OR REPLACE FORCE NONEDITIONABLE VIEW "SPDD"."V_EBI_IDENTIFICACION_PROBLEMA" ("ID_PROY_INVERSION", "CODIGO", "VERSION", "CODIGO_ENTIDAD", "ANTECEDENTES", "SITUACION_ACTUAL", "DESCRIPCION_DEL_UNIVERSO", "CUANTIFICACION_DEL_UNIVERSO", "LOCALIZACION_DEL_UNIVERSO", "ARBOL_DEL_PROBLEMA", "FECHA_DE_INCORPORACION", "DESCRIPCION_DEL_PROYECTO") AS select pi.id_proy_inversion,
pi.codigo,
pi.version,
pi.codigo_entidad,
pi.antecedente as antecedentes,
pi.SITUACION AS situacion_actual,
pi.DESCRIPCION_UNIVERSO as descripcion_del_universo,
pi.CUANTIFICACION as cuantificacion_del_universo,
        CASE 
          WHEN (SELECT COUNT(*)FROM SPDD_BP_PROY_INV_LOCALIZA WHERE ID_PROY_INVERSION =PI.ID_PROY_INVERSION) = 0 THEN 'Distrital'

          ELSE 'Localidad'
        END  LOCALIZACION_DEL_UNIVERSO,
ar.nombre as arbol_del_problema,
ar.fecha as FECHA_DE_INCORPORACION,
 CASE 
          WHEN pi.descripcion is null then ''
          else  TO_CHAR(dbms_lob.substr(pi.descripcion, 3999, 1 )) end descripcion_del_proyecto
from 
SPDD_BP_PROYECTO_INVERSION pi,
SPDD_BP_PROY_INV_FILE_ARBOL ar
where pi.id_proy_inversion = ar.id_proy_inversion
and pi.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO')
  GRANT SELECT ON "SPDD"."V_EBI_IDENTIFICACION_PROBLEMA" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."V_EBI_IDENTIFICACION_PROBLEMA" TO "SPDD_CONSULTA"
  GRANT DELETE ON "SPDD"."V_EBI_IDENTIFICACION_PROBLEMA" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."V_EBI_IDENTIFICACION_PROBLEMA" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."V_EBI_IDENTIFICACION_PROBLEMA" TO "SPDD_ADMIN"
