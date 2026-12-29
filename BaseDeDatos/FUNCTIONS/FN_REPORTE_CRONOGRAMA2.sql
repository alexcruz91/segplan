--------------------------------------------------------
--  DDL for Function FN_REPORTE_CRONOGRAMA2
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE FUNCTION "SPDD"."FN_REPORTE_CRONOGRAMA2" 
(
P_ID_PLAN_DESARROLLO SPDD_PDD.ID_PLAN_DESARROLLO%type,
P_VIGENCIA spdd_pa_inconsistencia.vigencia%type,
P_CODIGO_ENTIDAD SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD%type, 
P_ID_PROY_INVERSION spdd_pa_inconsistencia.id_proy_inversion%type,
P_MOMENTO spdd_pa_inconsistencia.momento%TYPE
)
RETURN INT
AS
/*
Módulo: Inconsistencias
Creado por: Andrés Morales - SoftManagement S.A
Fecha Creación: 28/09/2021
Fecha Actualización: 20/03/2026
Función: Consulta y registra las inconsistencias reporte cronograma 2
Nombre: Proyectos con descripción de tareas "No desagregados" cuya ponderación vertical de todas las tareas es diferente al 100%
*/
V_RETORNO INT:=1;
BEGIN
INSERT INTO spdd_pa_inconsistencia (
SELECT DISTINCT
0, 
'Cronograma de Tareas', 
'Tareas de Primer Nivel', 
0, 
1, 
2, 
'Proyectos con descripción de tareas "No desagregados" cuya ponderación vertical de todas las tareas es diferente al 100%',
(SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'PA_INCONSISTENCIA_ACTIVA'), 
'', 
VIGENCIA, 
ID_PROY_INVERSION,
P_MOMENTO, NULL, NULL
FROM 
V_REPORTE_INCO_CRONOGRAMA
WHERE 
PONDERACION IS NOT NULL
AND NIVEL IN ('NIVEL_1','NIVEL_2','NIVEL_3')
AND ID_PLAN_DESARROLLO = P_ID_PLAN_DESARROLLO
AND VIGENCIA = P_VIGENCIA
AND CODIGO_ENTIDAD = P_CODIGO_ENTIDAD
AND (ID_PROY_INVERSION = P_ID_PROY_INVERSION OR P_ID_PROY_INVERSION = 0)
GROUP BY 
VIGENCIA, 
ID_PROY_INVERSION
HAVING 
SUM(PONDERACION) <> 100);
RETURN V_RETORNO;

EXCEPTION
WHEN OTHERS THEN 
V_RETORNO := 0;
RETURN V_RETORNO;
END FN_REPORTE_CRONOGRAMA2;
  GRANT EXECUTE ON "SPDD"."FN_REPORTE_CRONOGRAMA2" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."FN_REPORTE_CRONOGRAMA2" TO "SPDD_CONSULTA"
