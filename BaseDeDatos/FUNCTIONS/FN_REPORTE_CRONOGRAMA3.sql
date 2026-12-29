--------------------------------------------------------
--  DDL for Function FN_REPORTE_CRONOGRAMA3
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE FUNCTION "SPDD"."FN_REPORTE_CRONOGRAMA3" 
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
Modulo: Inconsistencias
Creado por: Andres Morales - SoftManagement S.A
Fecha Creacion: 28/09/2021
Fecha Modificacion : 1. 16/02/2026
                     2.
                     3. 
Autor Modificacion : 1. Leonardo Cruz
                     2. 
                     3. 
Objeto Modificacion: 1. RQ-304-2025: Aplicar inconsistencia solo a actividades en estado ACTIVO.
                     2. 
                     3.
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
    P_MOMENTO, NULL, NULL
FROM SPDD_PA_CRONOGRAMA_TAREA TAREA
    INNER JOIN SPDD_PA_CRONOGRAMA CRONOGRAMA ON CRONOGRAMA.ID_PA_CRONOGRAMA = TAREA.ID_PA_CRONOGRAMA
    INNER JOIN SPDD_BP_PROYECTO_INVERSION PROY ON PROY.ID_PROY_INVERSION = CRONOGRAMA.ID_PROY_INVERSION
    INNER JOIN SPDD_INFORMACION_PRESUPUESTAL ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = PROY.CODIGO 
    AND SPDD_INFORMACION_PRESUPUESTAL.CODIGO_DISTRITAL = PROY.CODIGO_ENTIDAD 
    AND SPDD_INFORMACION_PRESUPUESTAL.ID_PLAN_DESARROLLO = PROY.ID_PLAN_DESARROLLO 
	-- Subconsulta para obtener la version máxima
	INNER JOIN (
	    SELECT 
	        CODIGO, 
	        CODIGO_ENTIDAD, 
	        ID_PLAN_DESARROLLO,
	        MAX(VERSION) AS MAX_VERSION
	    FROM 
	        SPDD_BP_PROYECTO_INVERSION 
	    WHERE 
	        ACTUALIZADO = 0
	    GROUP BY 
	        CODIGO, CODIGO_ENTIDAD, ID_PLAN_DESARROLLO
	) max_pro ON PROY.CODIGO = max_pro.CODIGO 
	          AND PROY.CODIGO_ENTIDAD = max_pro.CODIGO_ENTIDAD
	          AND PROY.ID_PLAN_DESARROLLO = max_pro.ID_PLAN_DESARROLLO
	          AND PROY.VERSION = max_pro.MAX_VERSION
WHERE TAREA.ID_TAREA NOT IN (SELECT P.ID_TAREA FROM SPDD_PA_CRONOGRAMA_PROGRAMA P) 
	AND TAREA.ID_LS_ESTADO_TAREA <> (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'ESTADO_CRONOGRAMA_CONGELADO')

    /* RQ-304-2025: Aplicar inconsistencia solo a tareas en estado ACTIVO */
	AND TAREA.ID_LS_ESTADO_TAREA = 
	    (SELECT VALOR 
	     FROM SPDD.SPDD_REGLA_NEGOCIO_LS 
	     WHERE LLAVE = 'PA_ESTADO_CRONOGRAMA_ACTIVO')
    /* Fin RQ-304-2025 */

	AND TAREA.ID_LS_TIPO_TAREA = (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'PA_TIPO_CRONOGRAMA_NO_DESAGREGA')
	AND TAREA.ID_TAREA NOT IN (SELECT M.ID_TAREA FROM SPDD_PA_CRONOGRAMA_PROGRAMA M)
    AND PROY.ACTUALIZADO = 0    
    AND PROY.ID_PLAN_DESARROLLO = P_ID_PLAN_DESARROLLO
    AND SPDD_INFORMACION_PRESUPUESTAL.YEAR = P_VIGENCIA
    AND PROY.CODIGO_ENTIDAD = P_CODIGO_ENTIDAD
    AND (PROY.ID_PROY_INVERSION  = P_ID_PROY_INVERSION OR P_ID_PROY_INVERSION = 0)
);
    RETURN V_RETORNO;

 EXCEPTION
 WHEN OTHERS THEN 
    V_RETORNO := 0;
    RETURN V_RETORNO;
END FN_REPORTE_CRONOGRAMA3;
  GRANT EXECUTE ON "SPDD"."FN_REPORTE_CRONOGRAMA3" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."FN_REPORTE_CRONOGRAMA3" TO "SPDD_CONSULTA"
