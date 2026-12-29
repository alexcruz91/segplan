CREATE OR REPLACE PROCEDURE SPDD.SP_CONSULTA_INCONSISTENCIA_HIS 
(
    P_ID_PLAN_DESARROLLO SPDD_PDD.ID_PLAN_DESARROLLO%type,
    P_VIGENCIA spdd_pa_inconsistencia_his.vigencia%type,
    P_CODIGO_ENTIDAD SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD%type, 
    P_MOD_UBICACION spdd_pa_inconsistencia_his.modulo%type,
    P_MOD_CRONOGRAMA spdd_pa_inconsistencia_his.modulo%type,
    P_MOD_INDICADORES spdd_pa_inconsistencia_his.modulo%type,
    P_TIPO_INCONSISTENCIA spdd_pa_inconsistencia_his.tipo%type,
    P_TIPO_ALERTA spdd_pa_inconsistencia_his.tipo%type,
    P_ID_PROY_INVERSION spdd_pa_inconsistencia_his.id_proy_inversion%type,
    P_MOMENTO spdd_pa_inconsistencia_his.momento%TYPE,
    P_PLAN_APERTURA_ANTERIOR spdd_pa_inconsistencia_his.version%TYPE,
    datos_salida out sys_refcursor
)
/*
    Módulo: Inconsistencias
    Creado por: Freddy Sabogal - SoftManagement S.A
    Fecha Creación: 11/01/2022
    Fecha Actualización:
    Función: Consulta las inconsistencias historicas regitradas.
    Nombre: Inconsisencias
*/
AS
V_MODULO    VARCHAR2(500);
V_MOD1      VARCHAR2(100);
V_MOD2      VARCHAR2(100);
V_MOD3      VARCHAR2(100);
V_TIPO      VARCHAR2(100);
V_TIP1      VARCHAR2(100);
V_TIP2      VARCHAR2(100);
V_MOMENTO   VARCHAR2(50);
V_QUERY     VARCHAR2(10000);
BEGIN 

---Condiciones:
----Momento: Programación Reprogramación, Actualización
IF P_MOMENTO = 1 THEN
    V_MOMENTO:= 'IN (1, 2)';
END IF;

IF P_MOMENTO = 2 THEN
    V_MOMENTO:= 'IN (1, 3, 4)';
END IF;

IF P_MOMENTO = 3 THEN
   V_MOMENTO:= 'IN (1, 4)';
END IF;
---Módulo
V_MODULO:=' AND 1=1 AND (';
IF  P_MOD_UBICACION = 1    THEN 
    V_MOD1:= V_MODULO||' INCO.modulo = ''Ubicación de la inversión''';
    V_MODULO:=' OR ';
END IF;
IF  P_MOD_INDICADORES  = 1   THEN 
    V_MOD2:= V_MODULO||' INCO.modulo = ''Indicadores''';
    V_MODULO:=' OR ';
END IF;
--IF  P_MOD_CRONOGRAMA = 1 THEN 
    V_MOD3:= V_MODULO||' INCO.modulo = ''Cronograma de Tareas''';
    V_MODULO:=' OR ';
--END IF;

V_MODULO:= V_MOD1||V_MOD2||V_MOD3 || ' AND 1=1) ';
V_TIPO:=' AND 1=1 AND (';

IF  P_TIPO_INCONSISTENCIA = 1 THEN --Inconsitencias
    V_TIP1:= V_TIPO||' INCO.tipo = 0 ';
    V_TIPO:='OR';
END IF;

IF  P_TIPO_ALERTA = 1 THEN --Alerta
    V_TIP2:= V_TIPO||' INCO.tipo = 1 ';
END IF;

V_TIPO:= V_TIP1||V_TIP2 || ' AND 1=1) ';
---INDICADORES UNO

IF P_ID_PROY_INVERSION = 0 THEN 
    V_QUERY:='SELECT
            distinct  0 as id_inconsistencia,
            INCO.modulo, INCO.submodulo,
            INCO.tipo, CASE INCO.tipo
                WHEN 0 THEN (''	Inconsistencia'')
            ELSE (''Alerta'')
            END stringTipo,
            INCO.bloqueante bloqueante,
            CASE INCO.bloqueante
                WHEN 1 THEN (''Si'')
            ELSE (''No'')
            END stringbloqueante,
            INCO.consecutivo,    
            INCO.descripcion,
            INCO.ID_LS_ESTADO_INC idLsEstadoInc,
            CASE
                WHEN ID_LS_ESTADO_INC = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''PA_INCONSISTENCIA_CERRADA'')
                    THEN ''Cerrada''
                WHEN ID_LS_ESTADO_INC =  (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''PA_INCONSISTENCIA_SOLICITUD'')
                    THEN ''En solicitud de cierre''
                WHEN    
                    ID_LS_ESTADO_INC = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''PA_INCONSISTENCIA_ACTIVA'')
                    THEN ''Activa''
            END stringLsEstadoInc,
            '''' AS JUSTIFICACION,
            INCO.vigencia,
            INCO.momento,
            ('' '') as modulosconcatenados,
            ('' '') AS tiposconcatenados,
            APE.CODIGO_ENTIDAD as codigoEntidad,
            0 as codigoProyectoInversion,
            0 as nombreProyectoInversion,
            SPDD_REPORTE_ENTIDAD.nombre as nombreEntidadLocalidad,
            SPDD_PDD.ID_PLAN_DESARROLLO AS IdPlanDesarrollo,
            SPDD_PDD.nombre_plan AS NombrePlanDesarrollo,
            0 AS ID_PROY_INVERSION
        FROM
            spdd_pa_inconsistencia_his INCO
            INNER JOIN SPDD_PA_AFS_PLAN_APERTURA APE
            ON APE.ID_APERTURA = INCO.VERSION
            INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN
            ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
            INNER JOIN SPDD_PDD
            ON SPDD_PDD.ID_PLAN_DESARROLLO = PLAN.ID_PLAN_DESARROLLO
            INNER JOIN SPDD_REPORTE_ENTIDAD
            ON SPDD_REPORTE_ENTIDAD.CODIGO_DISTRITAL = APE.CODIGO_ENTIDAD
            INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE
            ON SPDD_ARGUMENTO_LISTA_SIMPLE.ID_ARGUMENTO = INCO.ID_LS_ESTADO_INC
        WHERE  
            INCO.MOMENTO ' || V_MOMENTO || ' AND INCO.VERSION = ' || P_PLAN_APERTURA_ANTERIOR ||  
            ' AND SPDD_PDD.ID_PLAN_DESARROLLO = '||P_ID_PLAN_DESARROLLO||' AND INCO.vigencia = '||P_VIGENCIA||' AND APE.CODIGO_ENTIDAD = '||P_CODIGO_ENTIDAD||V_MODULO||V_TIPO
            ||' ORDER  BY 2,8,1,10,11';    
ELSE
    V_QUERY:='SELECT
        distinct  0 as id_inconsistencia,
        INCO.modulo,
        INCO.submodulo,
        INCO.tipo,
        CASE INCO.tipo
        WHEN 0 
            THEN (''	Inconsistencia'')
        ELSE (''Alerta'')
        END stringTipo,
        INCO.bloqueante bloqueante,
        CASE INCO.bloqueante
            WHEN 1 THEN (''Si'')
        ELSE (''No'')
        END stringbloqueante,
        INCO.consecutivo,    
        INCO.descripcion,
        INCO.ID_LS_ESTADO_INC idLsEstadoInc,
        CASE
            WHEN ID_LS_ESTADO_INC = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''PA_INCONSISTENCIA_CERRADA'')
                THEN ''Cerrada''
            WHEN ID_LS_ESTADO_INC =  (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''PA_INCONSISTENCIA_SOLICITUD'')
                THEN ''En solicitud de cierre''
            WHEN    
                ID_LS_ESTADO_INC = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''PA_INCONSISTENCIA_ACTIVA'')
                THEN ''Activa''
        END stringLsEstadoInc,
        '''' AS JUSTIFICACION,
        INCO.vigencia,
        INCO.momento,
        ('' '') as modulosconcatenados,
        ('' '') AS tiposconcatenados,
        PROY.CODIGO_ENTIDAD as codigoEntidad,
        PROY.codigo as codigoProyectoInversion,
        PROY.nombre as nombreProyectoInversion,
        SPDD_REPORTE_ENTIDAD.nombre as nombreEntidadLocalidad,
        SPDD_PDD.ID_PLAN_DESARROLLO AS IdPlanDesarrollo,
        SPDD_PDD.nombre_plan AS NombrePlanDesarrollo,
        PROY.ID_PROY_INVERSION
    FROM
        spdd_pa_inconsistencia_his INCO
        INNER JOIN SPDD_BP_PROYECTO_INVERSION PROY
        ON PROY.ID_PROY_INVERSION = INCO.ID_PROY_INVERSION
        INNER JOIN SPDD_PDD
        ON SPDD_PDD.ID_PLAN_DESARROLLO = PROY.ID_PLAN_DESARROLLO
        INNER JOIN SPDD_REPORTE_ENTIDAD
        ON SPDD_REPORTE_ENTIDAD.CODIGO_DISTRITAL = PROY.CODIGO_ENTIDAD
        INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE
        ON SPDD_ARGUMENTO_LISTA_SIMPLE.ID_ARGUMENTO = INCO.ID_LS_ESTADO_INC
    WHERE  
        INCO.MOMENTO ' || V_MOMENTO || ' AND INCO.VERSION = ' || P_PLAN_APERTURA_ANTERIOR ||  
        ' AND SPDD_PDD.ID_PLAN_DESARROLLO = '||P_ID_PLAN_DESARROLLO||' AND INCO.vigencia = '||P_VIGENCIA||' AND PROY.CODIGO_ENTIDAD = '||P_CODIGO_ENTIDAD
        ||' AND (PROY.ID_PROY_INVERSION = '||P_ID_PROY_INVERSION||' OR '||P_ID_PROY_INVERSION||' = 0)' ||V_MODULO||V_TIPO||' ORDER  BY INCO.consecutivo';
END IF;

DBMS_OUTPUT.put_line ('Cadena 1:' ||V_QUERY);

EXECUTE IMMEDIATE V_QUERY;    
open datos_salida for
V_QUERY;
END;
/