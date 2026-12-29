CREATE OR REPLACE VIEW "SPDD"."V_EBI_IDENTIFICACION_PROBLEMA" AS
select DISTINCT pi.id_proy_inversion,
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
SPDD_BP_PROYECTO_INVERSION pi
LEFT JOIN SPDD_BP_PROY_INV_FILE_ARBOL ar ON AR.ID_PROY_INVERSION = PI.ID_PROY_INVERSION
WHERE pi.id_ls_estado <> (SELECT V.VALOR FROM SPDD_REGLA_NEGOCIO_LS V WHERE V.LLAVE= 'BP_PROY_INV_ESTADO_ELIMINADO');