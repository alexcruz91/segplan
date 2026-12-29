CREATE OR REPLACE FUNCTION SPDD."FN_REPORTE_UBICACION24" 
(
P_ID_PLAN_DESARROLLO SPDD_PDD.ID_PLAN_DESARROLLO%type,
P_VIGENCIA spdd_pa_inconsistencia.vigencia%type,
P_CODIGO_ENTIDAD SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD%type, 
P_ID_PROY_INVERSION spdd_pa_inconsistencia.id_proy_inversion%type
)
RETURN INT
AS
V_RETORNO INT:=1;
/*
Módulo: Inconsistencias
Creado por: Andrés Morales - SoftManagement S.A
Fecha Creación: 28/09/2021
Fecha Actualización:
Función: Consulta y registra  las inconsistencias reporte 24
Nombre: Proyecto de Inversión con grupos/situaciones/condiciones/sectores definidos en Banco de Proyectos sin Programación en Plan de Acción
*/
BEGIN
  INSERT INTO spdd_pa_inconsistencia (
SELECT DISTINCT
    0,                                  
    'Ubicación de la inversión',           
    'Grupos/Situaciones/Condiciones/Sectores',                                  
    0,                                  
    0,                                  
    24,      
    'Proyecto de Inversión con grupos/situaciones/condiciones/sectores definidos en Banco de Proyectos sin Programación en Plan de Acción',
    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),
    '',
    SPDD_INFORMACION_PRESUPUESTAL.YEAR,--FLUJO.VIGENCIA,
    PRO.ID_PROY_INVERSION ID_PROY_INVESION,
    1, NULL, NULL
FROM SPDD_BP_PROYECTO_INVERSION PRO
    INNER JOIN SPDD_BP_PROY_INV_POBLACION   
        ON SPDD_BP_PROY_INV_POBLACION.ID_PROY_INVERSION = PRO.ID_PROY_INVERSION
    INNER JOIN SPDD_BP_PROY_INV_ETNICO ETNICO 
            ON ETNICO.ID_POBLACION = SPDD_BP_PROY_INV_POBLACION.ID_POBLACION
    INNER JOIN SPDD_INFORMACION_PRESUPUESTAL    
        ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = PRO.CODIGO
        AND SPDD_INFORMACION_PRESUPUESTAL.CODIGO_DISTRITAL = PRO.CODIGO_ENTIDAD
WHERE PRO.ACTUALIZADO = 0
    AND PRO.VERSION = (
        SELECT MAX(VERSION)
        FROM SPDD_BP_PROYECTO_INVERSION
        WHERE CODIGO = PRO.CODIGO
            AND CODIGO_ENTIDAD = PRO.CODIGO_ENTIDAD
            AND ACTUALIZADO = 0
    )
    AND PRO.ID_PROY_INVERSION NOT IN (
        SELECT ID_PROY_INVERSION
        FROM SPDD_PA_INCONSISTENCIA
        WHERE CONSECUTIVO = 24
            AND MODULO = 'Ubicación de la inversión'
            AND VIGENCIA = SPDD_INFORMACION_PRESUPUESTAL.YEAR
            AND ID_LS_ESTADO_INC IN (
                SELECT VALOR
                FROM SPDD.SPDD_REGLA_NEGOCIO_LS
                WHERE LLAVE = 'PA_INCONSISTENCIA_CERRADA'
                    OR LLAVE = 'PA_INCONSISTENCIA_SOLICITUD'
            )
    )
    AND NOT EXISTS 
    (
    /* Retorna los grupos etnicos programados a un proyecto*/
    SELECT GETARIO.ID_ETNICO FROM SPDD_PA_ACT_UBI_ETARIO_GRUPO GETARIO WHERE GETARIO.ID_ETNICO = ETNICO.ID_ETNICO)
    AND PRO.id_plan_desarrollo = P_ID_PLAN_DESARROLLO
    AND SPDD_INFORMACION_PRESUPUESTAL.YEAR = P_VIGENCIA
    AND pro.codigo_entidad = P_CODIGO_ENTIDAD
    AND (PRO.ID_PROY_INVERSION  = P_ID_PROY_INVERSION OR P_ID_PROY_INVERSION = 0)
);
    RETURN V_RETORNO;
 EXCEPTION
 WHEN OTHERS THEN 
    V_RETORNO := 0;
    RETURN V_RETORNO;
END FN_REPORTE_UBICACION24;
/