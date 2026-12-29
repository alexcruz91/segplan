CREATE OR REPLACE FUNCTION SPDD."FN_REPORTE_UBICACION18" 
(
P_ID_PLAN_DESARROLLO SPDD_PDD.ID_PLAN_DESARROLLO%type,
P_VIGENCIA spdd_pa_inconsistencia.vigencia%type,
P_CODIGO_ENTIDAD SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD%type, 
P_ID_PROY_INVERSION spdd_pa_inconsistencia.id_proy_inversion%type
)
RETURN INT
AS
/*
Modulo: Inconsistencias
Creado por: Andres Morales - SoftManagement S.A
Fecha Creacion: 28/09/2021
Fecha Actualizacion:
Funcion: Consulta y registra  las inconsistencias reporte 18
Nombre: Proyecto de Inversion con politicas publicas asociadas en Banco de proyectos sin programacion en Plan de Accion asociacion
*/
V_RETORNO INT:=1;
BEGIN
  INSERT INTO spdd_pa_inconsistencia (
SELECT DISTINCT
    0,                                  
    'Ubicación de la inversión',           
    'Politicas Publicas',                                  
    1,
    0,
    18,      
    'Proyecto de Inversión con políticas públicas asociadas en Banco de proyectos sin programación en Plan de Acción asociación',
    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),
    '',
    SPDD_INFORMACION_PRESUPUESTAL.YEAR,--FLUJO.VIGENCIA,
    PROY.ID_PROY_INVERSION ID_PROY_INVESION,
    1, NULL, NULL
FROM
    spdd_pdd_politica_publica pp
    INNER JOIN spdd_bp_proy_inv_politica pip on pip.id_pol_pub = pp.id_pol_pub
    INNER JOIN SPDD_BP_PROYECTO_INVERSION Proy
    ON Proy.ID_PROY_INVERSION = pip.id_proy_inversion
    INNER JOIN SPDD_INFORMACION_PRESUPUESTAL ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = PROY.CODIGO    
    AND SPDD_INFORMACION_PRESUPUESTAL.CODIGO_DISTRITAL = PROY.CODIGO_ENTIDAD
    AND SPDD_INFORMACION_PRESUPUESTAL.ID_PLAN_DESARROLLO = PROY.ID_PLAN_DESARROLLO 
WHERE
PROY.ACTUALIZADO = 0
AND PROY.VERSION = (SELECT MAX(VERSION) FROM SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = PROY.CODIGO 
AND CODIGO_ENTIDAD = PROY.CODIGO_ENTIDAD AND ACTUALIZADO = 0 AND ID_PLAN_DESARROLLO = PROY.ID_PLAN_DESARROLLO)            
AND pip.id_proy_politica not in (select aup.id_proy_politica from spdd_pa_act_ubi_politica aup)
AND Proy.ID_LS_ESTADO = (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'BP_PROY_INV_ESTADO_REGISTRADO')
AND PROY.ID_PROY_INVERSION NOT IN  
        (
        SELECT 
                spdd_pa_inconsistencia.ID_PROY_INVERSION 
            FROM 
                spdd_pa_inconsistencia 
                INNER JOIN SPDD_BP_PROYECTO_INVERSION P ON P.ID_PROY_INVERSION = spdd_pa_inconsistencia.ID_PROY_INVERSION
            WHERE 
                CONSECUTIVO =  18 AND MODULO = 'Ubicación de la inversión' AND VIGENCIA = SPDD_INFORMACION_PRESUPUESTAL.YEAR
                AND P.ID_PLAN_DESARROLLO = PROY.ID_PLAN_DESARROLLO 
                AND ID_LS_ESTADO_INC IN (
                        SELECT 
                            VALOR 
                        FROM 
                            SPDD.SPDD_REGLA_NEGOCIO_LS 
                        WHERE 
                            LLAVE = 'PA_INCONSISTENCIA_CERRADA' OR LLAVE = 'PA_INCONSISTENCIA_SOLICITUD')
            )
    AND PROY.id_plan_desarrollo = P_ID_PLAN_DESARROLLO
    AND SPDD_INFORMACION_PRESUPUESTAL.YEAR = P_VIGENCIA
    AND Proy.CODIGO_ENTIDAD = P_CODIGO_ENTIDAD
    AND (PROY.ID_PROY_INVERSION  = P_ID_PROY_INVERSION OR P_ID_PROY_INVERSION = 0)
);

RETURN V_RETORNO;
EXCEPTION
 WHEN OTHERS THEN 
    V_RETORNO := 0;
    RETURN V_RETORNO;
END FN_REPORTE_UBICACION18;
/