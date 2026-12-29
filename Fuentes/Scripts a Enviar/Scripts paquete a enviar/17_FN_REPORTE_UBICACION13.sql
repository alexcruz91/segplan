CREATE OR REPLACE FUNCTION SPDD."FN_REPORTE_UBICACION13" 
RETURN INT
AS
/*
Módulo: Inconsistencias
Creado por: Andrés Morales - SoftManagement S.A
Fecha Creación: 28/09/2021
Fecha Actualización:
Función: Consulta y registra  las inconsistencias reporte 13
Nombre: Ubicación de la inversión con Anualización de recursos y sin magnitudes
*/
V_RETORNO INT:=1;
BEGIN
  INSERT INTO spdd_pa_inconsistencia (
SELECT DISTINCT
    0,                                  
    'Ubicación de la inversión',           
    'Anualización',                                  
    0,                                  
    1,                                  
    13,      
    'Ubicación de la inversión con Anualización de recursos y sin magnitudes',
    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),
    '',
    SPDD_INFORMACION_PRESUPUESTAL.YEAR,--FLUJO.VIGENCIA,
    PRO.ID_PROY_INVERSION ID_PROY_INVESION,
    1
FROM 
            SPDD_BP_PROYECTO_INVERSION PRO
            INNER JOIN V_REPORTE_INCO_UBICA_INV_13 VISTA ON VISTA.ID_PROY_INVERSION = PRO.ID_PROY_INVERSION 
            INNER JOIN SPDD_INFORMACION_PRESUPUESTAL ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = PRO.CODIGO
            AND SPDD_INFORMACION_PRESUPUESTAL.ID_PLAN_DESARROLLO = PRO.ID_PLAN_DESARROLLO
     WHERE PRO.ACTUALIZADO = 0
        AND PRO.VERSION = (SELECT MAX(VERSION) FROM SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = PRO.CODIGO AND CODIGO_ENTIDAD = PRO.CODIGO_ENTIDAD AND ACTUALIZADO = 0 )
        AND PRO.ID_PROY_INVERSION NOT IN  
        (
        SELECT 
                ID_PROY_INVERSION 
            FROM 
                SPDD_PA_INCONSISTENCIA 
            WHERE 
                CONSECUTIVO =  12 AND MODULO = 'Ubicación de la inversión' AND VIGENCIA = SPDD_INFORMACION_PRESUPUESTAL.YEAR
                AND ID_LS_ESTADO_INC IN (
                        SELECT 
                            VALOR 
                        FROM 
                            SPDD.SPDD_REGLA_NEGOCIO_LS 
                        WHERE 
                            LLAVE = 'PA_INCONSISTENCIA_CERRADA' OR LLAVE = 'PA_INCONSISTENCIA_SOLICITUD')
            )    
);
    RETURN V_RETORNO;

 EXCEPTION
 WHEN OTHERS THEN 
    V_RETORNO := 0;
    RETURN V_RETORNO;
END FN_REPORTE_UBICACION13;
/