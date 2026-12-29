CREATE OR REPLACE FUNCTION SPDD."FN_REPORTE_CRONOGRAMA4" 
(
P_ID_PLAN_DESARROLLO SPDD_PDD.ID_PLAN_DESARROLLO%type,
P_VIGENCIA spdd_pa_inconsistencia.vigencia%type,
P_CODIGO_ENTIDAD SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD%type, 
P_ID_PROY_INVERSION spdd_pa_inconsistencia.id_proy_inversion%type
)
RETURN INT
AS
/*
Módulo: Inconsistencias
Creado por: Andrés Morales - SoftManagement S.A
Fecha Creación: 28/09/2021
Fecha Actualización:
Función: Consulta y registra  las inconsistencias reporte cronograma 4
Nombre: Proyectos con descripción de tareas "No desagregados"  y que en la opción "periodicidad"  tienen sumatoria diferente al 100%
*/
V_RETORNO INT:=1;
BEGIN
  INSERT INTO spdd_pa_inconsistencia (
SELECT DISTINCT
    0,                                  
    'Cronograma de Tareas',             
    'Desagregadas y cuyo estado No sea congelado',                                
    0,                                  
    1,                                  
    4,      
    'Proyectos con descripción de tareas "No desagregados"  y que en la opción "periodicidad"  tienen sumatoria diferente al 100%',
    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),                                
    '',
    V_REPORTE_INCO_CRONOGRAMA.VIGENCIA,--FLUJO.VIGENCIA,                     
    V_REPORTE_INCO_CRONOGRAMA.ID_PROY_INVERSION,                                
    1, NULL, NULL
FROM 
    V_REPORTE_INCO_CRONOGRAMA
    INNER JOIN SPDD_PA_CRONOGRAMA_PROGRAMA
    ON SPDD_PA_CRONOGRAMA_PROGRAMA.ID_TAREA = V_REPORTE_INCO_CRONOGRAMA.ID_TAREA
WHERE 
    V_REPORTE_INCO_CRONOGRAMA.PONDERACION IS NOT NULL 
    AND ID_LS_ESTADO_TAREA <> (SELECT R.VALOR FROM SPDD_REGLA_NEGOCIO_LS R WHERE R.LLAVE = 'ESTADO_CRONOGRAMA_CONGELADO')
    AND ID_PLAN_DESARROLLO = P_ID_PLAN_DESARROLLO
    AND V_REPORTE_INCO_CRONOGRAMA.VIGENCIA = P_VIGENCIA
    AND CODIGO_ENTIDAD = P_CODIGO_ENTIDAD
    AND (ID_PROY_INVERSION  = P_ID_PROY_INVERSION OR P_ID_PROY_INVERSION = 0)
GROUP BY
    V_REPORTE_INCO_CRONOGRAMA.ID_PROY_INVERSION,
    V_REPORTE_INCO_CRONOGRAMA.ID_PLAN_DESARROLLO,
    V_REPORTE_INCO_CRONOGRAMA.VIGENCIA,
    V_REPORTE_INCO_CRONOGRAMA.ID_TAREA
HAVING 
    SUM(SPDD_PA_CRONOGRAMA_PROGRAMA.VALOR) <> 100);
RETURN V_RETORNO;
 EXCEPTION
 WHEN OTHERS THEN 
    V_RETORNO := 0;
    RETURN V_RETORNO;
END FN_REPORTE_CRONOGRAMA4;
/