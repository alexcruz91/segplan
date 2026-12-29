CREATE OR REPLACE FUNCTION SPDD."FN_REPORTE_CRONOGRAMA3" 
RETURN INT
AS
/*
Módulo: Inconsistencias
Creado por: Andrés Morales - SoftManagement S.A
Fecha Creación: 28/09/2021
Fecha Actualización:
Función: Consulta y registra  las inconsistencias reporte cronograma 3
Nombre: Proyectos con descripción de tareas "No desagregados" que no han sido programados en la opción "periodicidad" en la vigencia del plan
*/
V_RETORNO INT:=1;
BEGIN
  INSERT INTO spdd_pa_inconsistencia (
SELECT DISTINCT
    0,                                  
    'Cronograma de Tareas',              
    'Programación Cronograma de Tareas',                                
    0,                                  
    1,                                  
    3,      
    'Proyectos con descripción de tareas "No desagregados" que no han sido programados en la opción "periodicidad" en la vigencia del plan',
    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),                                
    '',                    
    SPDD_INFORMACION_PRESUPUESTAL.YEAR,                           
    PROY.ID_PROY_INVERSION,                                
    1
FROM SPDD_PA_CRONOGRAMA_TAREA TAREA
    INNER JOIN SPDD_PA_CRONOGRAMA CRONOGRAMA ON CRONOGRAMA.ID_PA_CRONOGRAMA = TAREA.ID_PA_CRONOGRAMA
    INNER JOIN SPDD_BP_PROYECTO_INVERSION PROY ON PROY.ID_PROY_INVERSION = CRONOGRAMA.ID_PROY_INVERSION
    INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE ARG_LS ON ARG_LS.ID_ARGUMENTO = TAREA.ID_LS_TIPO_TAREA
    INNER JOIN SPDD_REGLA_NEGOCIO_LS REG_LS ON REG_LS.VALOR = ARG_LS.ID_ARGUMENTO
    INNER JOIN SPDD_PDD ON PROY.ID_PLAN_DESARROLLO =  SPDD_PDD.ID_PLAN_DESARROLLO
    INNER JOIN SPDD_REPORTE_ENTIDAD ON SPDD_REPORTE_ENTIDAD.CODIGO_DISTRITAL = PROY.CODIGO_ENTIDAD
    INNER JOIN SPDD_INFORMACION_PRESUPUESTAL ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = PROY.CODIGO
WHERE REG_LS.LLAVE LIKE 'PA_TIPO_CRONOGRAMA_NO_DESAGREGA'
    AND TAREA.ID_TAREA NOT IN (SELECT P.ID_TAREA FROM SPDD_PA_CRONOGRAMA_PROGRAMA P) 
	AND TAREA.ID_LS_ESTADO_TAREA <> (SELECT m.valor FROM SPDD_REGLA_NEGOCIO_LS m WHERE m.llave = 'ESTADO_CRONOGRAMA_CONGELADO')
    AND PROY.ACTUALIZADO = 0
    AND PROY.VERSION = (SELECT MAX(VERSION) FROM SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = PROY.CODIGO AND CODIGO_ENTIDAD = PROY.CODIGO_ENTIDAD AND ACTUALIZADO = 0 )       
);
    RETURN V_RETORNO;

 EXCEPTION
 WHEN OTHERS THEN 
    V_RETORNO := 0;
    RETURN V_RETORNO;
END FN_REPORTE_CRONOGRAMA3;

