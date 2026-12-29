--------------------------------------------------------
--  DDL for Function FN_ENTIDAD_EMPRESA
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE FUNCTION "SPDD"."FN_ENTIDAD_EMPRESA" 
  (
     P_ID_PROYECTO_INVERSION INT
  )
   RETURN INT
AS
/***************************************************************************
Módulo: Reporte Ficha Ebi
Creado por: Andrés Morales - SoftManagement S.A
Fecha Creación: 28/09/2021
Fecha Actualización:
Función: Retorna si es empresa o entidad
****************************************************************************/
    V_RESULTADO INT;
BEGIN
    SELECT 
    CASE 
        WHEN spdd_banco_de_proyectos.ID_BANCO_PROYECTO = 2 THEN 1
        WHEN spdd_banco_de_proyectos.ID_BANCO_PROYECTO = 3 THEN 1
    ELSE 0
    END CON_EMPRESA INTO V_RESULTADO
    FROM spdd_bp_proyecto_inversion
    INNER JOIN spdd_entidad ON spdd_entidad.CODIGO_ENTIDAD  = spdd_bp_proyecto_inversion.CODIGO_ENTIDAD
    INNER JOIN spdd_banco_de_proyectos  ON spdd_banco_de_proyectos.id_banco_proyecto = spdd_entidad.id_banco_proyecto
    WHERE spdd_bp_proyecto_inversion.id_proy_inversion = P_ID_PROYECTO_INVERSION;
   RETURN V_RESULTADO;
END;
  GRANT EXECUTE ON "SPDD"."FN_ENTIDAD_EMPRESA" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."FN_ENTIDAD_EMPRESA" TO "SPDD_CONSULTA"
