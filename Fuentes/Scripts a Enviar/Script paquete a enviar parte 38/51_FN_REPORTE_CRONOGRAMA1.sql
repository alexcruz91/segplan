CREATE OR REPLACE FUNCTION SPDD."FN_REPORTE_CRONOGRAMA1" 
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
    Función: Consulta y registra  las inconsistencias reporte cronograma 1
    Nombre: Proyectos con tareas de ultimo nivel de desagregación sin ponderación
    */
V_RETORNO INT:=1;
BEGIN
  INSERT INTO spdd_pa_inconsistencia (
SELECT DISTINCT
    0,                                  
    'Cronograma de Tareas',           
    'Tareas de Tercer Nivel',                                
    0,                                  
    1,                                  
    1,      
    'Proyectos con tareas de ultimo nivel de desagregación sin ponderación',
    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),                                
    '',                    
    VIGENCIA,                           
    ID_PROY_INVERSION,
    1, NULL, NULL
FROM 
    V_REPORTE_INCO_CRONOGRAMA
WHERE 
       (PONDERACION IS NULL AND 
        ID_LS_TIPO_TAREA =  (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_TIPO_CRONOGRAMA_NO_DESAGREGA')
            AND NIVEL IN ('NIVEL_1', 'NIVEL_2') ) OR
      (PONDERACION IS NULL AND NIVEL IN ('NIVEL_3') )
AND id_plan_desarrollo = P_ID_PLAN_DESARROLLO
AND VIGENCIA = P_VIGENCIA
AND CODIGO_ENTIDAD = P_CODIGO_ENTIDAD
AND (ID_PROY_INVERSION  = P_ID_PROY_INVERSION OR P_ID_PROY_INVERSION = 0)
GROUP BY 
    VIGENCIA,                           
    ID_PROY_INVERSION);
    RETURN V_RETORNO;
 EXCEPTION
 WHEN OTHERS THEN 
    V_RETORNO := 0;
    RETURN V_RETORNO;
END FN_REPORTE_CRONOGRAMA1;
/