CREATE OR REPLACE PROCEDURE SPDD."SP_ACTUALIZA_INCONSISTENCIA" 
(
    P_ID_PLAN_DESARROLLO SPDD_PDD.ID_PLAN_DESARROLLO%type,
    P_VIGENCIA spdd_pa_inconsistencia.VIGENCIA%type,
    P_CODIGO_ENTIDAD SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD%type, 
    P_ID_PROY_INVERSION spdd_pa_inconsistencia.ID_PROY_INVERSION%type,
    P_MODULO spdd_pa_inconsistencia.MODULO%type,
    P_CONSECUTIVO spdd_pa_inconsistencia.CONSECUTIVO%type,
    P_JUSTIFICACION spdd_pa_inconsistencia.JUSTIFICACION%type,
    P_ESTADO INT,
    P_RESPUESTA  OUT VARCHAR
)
AS
/*
    Módulo: Inconsistencias
    Creado por: Andrés Morales - SoftManagement S.A
    Fecha Creación: 28/09/2021
    Fecha Actualización:
    Función: Actualiza el estado de las inconsistencias.
*/
V_RESPUESTA VARCHAR2(100);
V_ESTADO_INCONSISTENCIA INT;
V_ESTADO_ACTIVA INT;
BEGIN

IF P_ESTADO = 0 THEN
    SELECT VALOR INTO V_ESTADO_INCONSISTENCIA  FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_SOLICITUD';
    SELECT VALOR INTO V_ESTADO_ACTIVA FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA';
ELSE
    SELECT VALOR INTO V_ESTADO_INCONSISTENCIA  FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_CERRADA';
    SELECT VALOR INTO V_ESTADO_ACTIVA FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_SOLICITUD';
END IF;

    IF P_ID_PROY_INVERSION = 0 AND P_JUSTIFICACION IS NOT NULL THEN
        UPDATE spdd_pa_inconsistencia
        SET
            justificacion = P_JUSTIFICACION,
             id_ls_estado_inc = (
                CASE 
                WHEN P_ESTADO = 0 THEN --&& spdd_pa_inconsistencia.id_ls_estado_inc = 533;
                    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_SOLICITUD') --Solicitud Cierre
                WHEN P_ESTADO = 1 THEN ----&& spdd_pa_inconsistencia.id_ls_estado_inc = 639;
                    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_CERRADA') --Cerrada
                END
            )
        WHERE spdd_pa_inconsistencia.ID_INCONSISTENCIA IN 
        (
            SELECT 
                spdd_pa_inconsistencia.ID_INCONSISTENCIA
            FROM 
                spdd_pa_inconsistencia
                INNER JOIN SPDD_BP_PROYECTO_INVERSION
                ON SPDD_BP_PROYECTO_INVERSION.ID_PROY_INVERSION = spdd_pa_inconsistencia.ID_PROY_INVERSION
                INNER JOIN SPDD_INFORMACION_PRESUPUESTAL 
                ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = SPDD_BP_PROYECTO_INVERSION.CODIGO
            WHERE 
                SPDD_INFORMACION_PRESUPUESTAL.YEAR = P_VIGENCIA
                --AND SPDD_BP_PROYECTO_INVERSION.ID_PLAN_DESARROLLO = P_ID_PLAN_DESARROLLO
                AND SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD = P_CODIGO_ENTIDAD
                AND spdd_pa_inconsistencia.CONSECUTIVO =P_CONSECUTIVO
                AND spdd_pa_inconsistencia.MODULO = P_MODULO
                AND spdd_pa_inconsistencia.ID_LS_ESTADO_INC = V_ESTADO_ACTIVA
        );
    ELSIF P_ID_PROY_INVERSION = 0 THEN
    	UPDATE spdd_pa_inconsistencia
        SET
            id_ls_estado_inc = (
                CASE 
                WHEN P_ESTADO = 0 THEN --&& spdd_pa_inconsistencia.id_ls_estado_inc = 533;
                    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_SOLICITUD') --Solicitud Cierre
                WHEN P_ESTADO = 1 THEN ----&& spdd_pa_inconsistencia.id_ls_estado_inc = 639;
                    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_CERRADA') --Cerrada
                END
            )
        WHERE spdd_pa_inconsistencia.ID_INCONSISTENCIA IN 
        (
            SELECT 
                spdd_pa_inconsistencia.ID_INCONSISTENCIA
            FROM 
                spdd_pa_inconsistencia
                INNER JOIN SPDD_BP_PROYECTO_INVERSION
                ON SPDD_BP_PROYECTO_INVERSION.ID_PROY_INVERSION = spdd_pa_inconsistencia.ID_PROY_INVERSION
                INNER JOIN SPDD_INFORMACION_PRESUPUESTAL 
                ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = SPDD_BP_PROYECTO_INVERSION.CODIGO
            WHERE 
                SPDD_INFORMACION_PRESUPUESTAL.YEAR = P_VIGENCIA
                --AND SPDD_BP_PROYECTO_INVERSION.ID_PLAN_DESARROLLO = P_ID_PLAN_DESARROLLO
                AND SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD = P_CODIGO_ENTIDAD
                AND spdd_pa_inconsistencia.CONSECUTIVO =P_CONSECUTIVO
                AND spdd_pa_inconsistencia.MODULO = P_MODULO
                AND spdd_pa_inconsistencia.ID_LS_ESTADO_INC = V_ESTADO_ACTIVA
        );
    ELSIF P_ID_PROY_INVERSION <> 0 AND P_JUSTIFICACION IS NULL THEN
    	UPDATE spdd_pa_inconsistencia
        SET
            id_ls_estado_inc = (
                CASE 
                WHEN P_ESTADO = 0 THEN 
                    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_SOLICITUD') --Solicitud Cierre
                WHEN P_ESTADO = 1 THEN 
                    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_CERRADA') --Cerrada
                END
            )
            
        WHERE spdd_pa_inconsistencia.ID_INCONSISTENCIA IN 
        (
            SELECT 
                spdd_pa_inconsistencia.ID_INCONSISTENCIA
            FROM 
                spdd_pa_inconsistencia
                INNER JOIN SPDD_BP_PROYECTO_INVERSION
                ON SPDD_BP_PROYECTO_INVERSION.ID_PROY_INVERSION = spdd_pa_inconsistencia.ID_PROY_INVERSION
                INNER JOIN SPDD_INFORMACION_PRESUPUESTAL 
                ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = SPDD_BP_PROYECTO_INVERSION.CODIGO
            WHERE 
                SPDD_INFORMACION_PRESUPUESTAL.YEAR = P_VIGENCIA
             --   AND SPDD_BP_PROYECTO_INVERSION.ID_PLAN_DESARROLLO = P_ID_PLAN_DESARROLLO
                AND SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD = P_CODIGO_ENTIDAD
                AND spdd_pa_inconsistencia.CONSECUTIVO =P_CONSECUTIVO
                AND spdd_pa_inconsistencia.MODULO = P_MODULO
                AND spdd_pa_inconsistencia.ID_PROY_INVERSION = P_ID_PROY_INVERSION
        );
    ELSE
    
          UPDATE spdd_pa_inconsistencia
        SET
            justificacion = P_JUSTIFICACION,
            id_ls_estado_inc = (
                CASE 
                WHEN P_ESTADO = 0 THEN 
                    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_SOLICITUD') --Solicitud Cierre
                WHEN P_ESTADO = 1 THEN 
                    (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_CERRADA') --Cerrada
                END
            )
            
        WHERE spdd_pa_inconsistencia.ID_INCONSISTENCIA IN 
        (
            SELECT 
                spdd_pa_inconsistencia.ID_INCONSISTENCIA
            FROM 
                spdd_pa_inconsistencia
                INNER JOIN SPDD_BP_PROYECTO_INVERSION
                ON SPDD_BP_PROYECTO_INVERSION.ID_PROY_INVERSION = spdd_pa_inconsistencia.ID_PROY_INVERSION
                INNER JOIN SPDD_INFORMACION_PRESUPUESTAL 
                ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = SPDD_BP_PROYECTO_INVERSION.CODIGO
            WHERE 
                SPDD_INFORMACION_PRESUPUESTAL.YEAR = P_VIGENCIA
             --   AND SPDD_BP_PROYECTO_INVERSION.ID_PLAN_DESARROLLO = P_ID_PLAN_DESARROLLO
                AND SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD = P_CODIGO_ENTIDAD
                AND spdd_pa_inconsistencia.CONSECUTIVO =P_CONSECUTIVO
                AND spdd_pa_inconsistencia.MODULO = P_MODULO
                AND spdd_pa_inconsistencia.ID_PROY_INVERSION = P_ID_PROY_INVERSION
        );
    END IF;
V_RESPUESTA := 'Se ejecuto la actualizacion con exito';    
P_RESPUESTA:=V_RESPUESTA;

END;
/