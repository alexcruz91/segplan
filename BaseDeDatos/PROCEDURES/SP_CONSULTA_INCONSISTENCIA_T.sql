--------------------------------------------------------
--  DDL for Procedure SP_CONSULTA_INCONSISTENCIA_T
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_CONSULTA_INCONSISTENCIA_T" 
(
    P_ID_PLAN_DESARROLLO SPDD_PDD.ID_PLAN_DESARROLLO%type,
    P_VIGENCIA spdd_pa_inconsistencia.vigencia%type,
    P_CODIGO_ENTIDAD SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD%type, 
    P_MOD_UBICACION spdd_pa_inconsistencia.modulo%type,
    P_MOD_CRONOGRAMA spdd_pa_inconsistencia.modulo%type,
    P_MOD_INDICADORES spdd_pa_inconsistencia.modulo%type,
    P_TIPO_INCONSISTENCIA spdd_pa_inconsistencia.tipo%type,
    P_TIPO_ALERTA spdd_pa_inconsistencia.tipo%type,
    P_ID_PROY_INVERSION spdd_pa_inconsistencia.id_proy_inversion%type,
    P_MOMENTO spdd_pa_inconsistencia.momento%TYPE,
    datos_salida out sys_refcursor
)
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
V_QUERY_INDICADOR_1 VARCHAR2(4000);
V_QUERY_INDICADOR_2 VARCHAR2(4000);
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
    V_MOD1:= V_MODULO||' spdd_pa_inconsistencia.modulo = ''Ubicación de la inversión''';
    V_MODULO:=' OR ';
END IF;
IF  P_MOD_INDICADORES  = 1   THEN 
    V_MOD2:= V_MODULO||' spdd_pa_inconsistencia.modulo = ''Indicadores''';
    V_MODULO:=' OR ';
END IF;
IF  P_MOD_CRONOGRAMA = 1 THEN 
    V_MOD3:= V_MODULO||' spdd_pa_inconsistencia.modulo = ''Cronograma de Tareas''';
    V_MODULO:=' OR ';
END IF;

V_MODULO:= V_MOD1||V_MOD2||V_MOD3 || ' AND 1=1) ';
V_TIPO:=' AND 1=1 AND (';

IF  P_TIPO_INCONSISTENCIA = 1 THEN --Inconsitencias
    V_TIP1:= V_TIPO||' spdd_pa_inconsistencia.tipo = 0 ';
    V_TIPO:='OR';
END IF;

IF  P_TIPO_ALERTA = 1 THEN --Alerta
    V_TIP2:= V_TIPO||' spdd_pa_inconsistencia.tipo = 1 ';
END IF;

V_TIPO:= V_TIP1||V_TIP2 || ' AND 1=1) ';
---INDICADORES UNO
IF P_MOD_INDICADORES  = 1  AND P_TIPO_INCONSISTENCIA = 1 THEN 
V_QUERY_INDICADOR_1:=' UNION
    SELECT
            DISTINCT
            0 AS ID_INCONSISTENCIA,
            ''Indicadores'' AS modulo,
            ''Anualización'' AS submodulo,
            0 AS TIPO,
            ''Inconsistencia'' AS STRINGTIPO,
            CASE SPDD_ENTIDAD.ID_LS_CLASIFICACION
                WHEN (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''CLASIFICACION_AL'') THEN
                0
            ELSE
                1
            END BLOQUEANTE,  
             CASE SPDD_ENTIDAD.ID_LS_CLASIFICACION
                WHEN (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''CLASIFICACION_AL'') THEN
                ''No''
            ELSE
                ''Si''
            END STRINGBLOQUEANTE,                
            1 AS CONSECUTIVO,    
            ''Indicadores Asociados desde Instrumentos de Planeación que no han sido programados por la entidad'' AS DESCRIPCION,
            533 AS idLsEstadoInc,
            ''Activa'' AS STRINGLSESTADOINC,
            '''' AS JUSTIFICACION,
            SPDD_PA_INDICADOR.VIGENCIA,
            1 AS MOMENTO,
            '' '' AS MODULOSCONCATENADOS,
            '' '' AS TIPOSCONCATENADOS,
            SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD AS CODIGOENTIDAD,
            0 AS CODIGOPROYECTOINVERSION,
            0 AS NOMBREPROYECTOINVERSION,
            '' '' AS NOMBREENTIDADLOCALIDAD,
                SPDD_PDD.ID_PLAN_DESARROLLO AS IDPLANDESARROLLO,
            '' ''  AS NOMBREPLANDESARROLLO,
            0 AS ID_PROY_INVERSION
        FROM 
            SPDD_PDD_INDICADOR
            INNER JOIN SPDD_PDD_MP_INDICADOR
            ON SPDD_PDD_MP_INDICADOR.ID_INDICADOR = SPDD_PDD_INDICADOR.ID_INDICADOR
            INNER JOIN SPDD_PDD_MP_INDICADOR_ENTIDAD
            ON SPDD_PDD_MP_INDICADOR_ENTIDAD.ID_META_PROD_IND = SPDD_PDD_MP_INDICADOR.ID_META_PROD_IND
            INNER JOIN SPDD_PA_INDICADOR
            ON SPDD_PA_INDICADOR.ID_MP_IND_ENTIDAD = SPDD_PDD_MP_INDICADOR_ENTIDAD.ID_MP_IND_ENTIDAD
            INNER JOIN SPDD_REPORTE_ENTIDAD
            ON SPDD_REPORTE_ENTIDAD.CODIGO_DISTRITAL = SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD
            INNER JOIN SPDD_ENTIDAD
                ON SPDD_ENTIDAD.CODIGO_ENTIDAD = SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD
            INNER JOIN SPDD_PDD_META_PRODUCTO
            ON SPDD_PDD_META_PRODUCTO.ID_META_PRODUCTO = SPDD_PDD_MP_INDICADOR.ID_META_PRODUCTO
            INNER JOIN SPDD_PDD_META_RESULTADO
            ON SPDD_PDD_META_RESULTADO.ID_META_RESULTADO = SPDD_PDD_META_PRODUCTO.ID_META_RESULTADO
            INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO
            ON SPDD_PDD_NIVEL_ATRIBUTO.ID_ATRIBUTO = SPDD_PDD_META_RESULTADO.ID_PROY_ESTRATEGICO
            INNER JOIN SPDD_PDD_NIVEL
            ON SPDD_PDD_NIVEL.ID_PDD_NIVEL = SPDD_PDD_NIVEL_ATRIBUTO.ID_PDD_NIVEL
            INNER JOIN SPDD_PDD
            ON SPDD_PDD.ID_PLAN_DESARROLLO = SPDD_PDD_NIVEL.ID_PLAN_DESARROLLO
        WHERE 
            SPDD_PA_INDICADOR.ID_PA_INDICADOR NOT IN (SELECT ID_PA_INDICADOR FROM SPDD_PA_INDICADOR_ANUALIZA)
            AND SPDD_PDD.ID_PLAN_DESARROLLO = '||P_ID_PLAN_DESARROLLO||' AND SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD = '||P_CODIGO_ENTIDAD||' AND SPDD_PA_INDICADOR.VIGENCIA = '||P_VIGENCIA ;
---INDICADORES DOS
        V_QUERY_INDICADOR_2:='UNION SELECT
                DISTINCT
                0 AS ID_INCONSISTENCIA,
                ''Indicadores'' AS modulo,
                ''Anualización'' AS submodulo,
                0 AS TIPO,
                ''Inconsistencia'' AS STRINGTIPO,
                CASE SPDD_ENTIDAD.ID_LS_CLASIFICACION
                    WHEN (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''CLASIFICACION_AL'') THEN
                    0
                ELSE
                    1
                END BLOQUEANTE,  
                CASE SPDD_ENTIDAD.ID_LS_CLASIFICACION
                    WHEN (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''CLASIFICACION_AL'') THEN
                    ''No''
                ELSE
                    ''Si''
                END STRINGBLOQUEANTE,       
                2 AS CONSECUTIVO,    
                ''Anualización de indicadores no corresponde con el tipo de anualización'' AS DESCRIPCION,
                533 AS idLsEstadoInc,
                ''Activa'' AS STRINGLSESTADOINC,
                '''' AS JUSTIFICACION,
                SPDD_PA_INDICADOR.VIGENCIA,
                1 AS MOMENTO,
                '''' AS MODULOSCONCATENADOS,
                '''' AS TIPOSCONCATENADOS,
                SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD AS CODIGOENTIDAD,
                0 AS CODIGOPROYECTOINVERSION,
                0 AS NOMBREPROYECTOINVERSION,
                '''' AS NOMBREENTIDADLOCALIDAD,
                SPDD_PDD.ID_PLAN_DESARROLLO AS IDPLANDESARROLLO,
                ''''  AS NOMBREPLANDESARROLLO,
                0 AS ID_PROY_INVERSION
        FROM SPDD_PDD_INDICADOR
        INNER JOIN SPDD_PDD_MP_INDICADOR
        ON SPDD_PDD_MP_INDICADOR.ID_INDICADOR = SPDD_PDD_INDICADOR.ID_INDICADOR
        INNER JOIN SPDD_PDD_MP_INDICADOR_ENTIDAD
        ON spdd_pdd_mp_indicador_entidad.id_meta_prod_ind = spdd_pdd_mp_indicador.id_meta_prod_ind
        --SPDD_PDD_MP_INDICADOR_ENTIDAD
        INNER JOIN SPDD_PA_INDICADOR
        ON SPDD_PA_INDICADOR.ID_MP_IND_ENTIDAD = SPDD_PDD_MP_INDICADOR_ENTIDAD.ID_MP_IND_ENTIDAD
        INNER JOIN SPDD_REPORTE_ENTIDAD
        ON SPDD_REPORTE_ENTIDAD.CODIGO_DISTRITAL = SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD
        INNER JOIN SPDD_ENTIDAD
            ON SPDD_ENTIDAD.CODIGO_ENTIDAD = SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD
        INNER JOIN SPDD_PDD_META_PRODUCTO
        ON spdd_pdd_meta_producto.id_meta_producto = SPDD_PDD_MP_INDICADOR.ID_META_PRODUCTO
        INNER JOIN SPDD_PDD_META_RESULTADO
        ON SPDD_PDD_META_RESULTADO.ID_META_RESULTADO = spdd_pdd_meta_producto.id_meta_resultado
        INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO
        ON SPDD_PDD_NIVEL_ATRIBUTO.ID_ATRIBUTO = spdd_pdd_meta_resultado.id_proy_estrategico
        INNER JOIN SPDD_PDD_NIVEL
        ON SPDD_PDD_NIVEL.ID_PDD_NIVEL = spdd_pdd_nivel_atributo.id_pdd_nivel
        INNER JOIN SPDD_PDD
        ON SPDD_PDD.ID_PLAN_DESARROLLO = spdd_pdd_nivel.id_plan_desarrollo
        INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE
        ON SPDD_ARGUMENTO_LISTA_SIMPLE.ID_ARGUMENTO = SPDD_PDD_MP_INDICADOR_ENTIDAD.ID_LS_TIPO_ANUAL
        WHERE 
        SPDD_PA_INDICADOR.ID_PA_INDICADOR IN (SELECT ID_PA_INDICADOR FROM SPDD_PA_INDICADOR_ANUALIZA )
        AND FN_REPORTE_ANUALIZACION31(SPDD_PA_INDICADOR.VIGENCIA,SPDD_PDD.ID_PLAN_DESARROLLO, SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD, SPDD_PA_INDICADOR.ID_LS_TIPO_ANUALIZA, SPDD_PA_INDICADOR.ID_PA_INDICADOR) = 0
        AND SPDD_PDD.ID_PLAN_DESARROLLO = '||P_ID_PLAN_DESARROLLO||' AND SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD = '||P_CODIGO_ENTIDAD||' AND SPDD_PA_INDICADOR.VIGENCIA = '||P_VIGENCIA;
    END IF;


IF P_ID_PROY_INVERSION = 0 THEN 
    V_QUERY:='SELECT
            distinct
            0 as id_inconsistencia,
            spdd_pa_inconsistencia.modulo,
            spdd_pa_inconsistencia.submodulo,
            spdd_pa_inconsistencia.tipo,
            CASE spdd_pa_inconsistencia.tipo
                WHEN 0 THEN (''	Inconsistencia'')
            ELSE (''Alerta'')
            END stringTipo,
            spdd_pa_inconsistencia.bloqueante bloqueante,
            CASE spdd_pa_inconsistencia.bloqueante
                WHEN 1 THEN (''Si'')
            ELSE (''No'')
            END stringbloqueante,
            spdd_pa_inconsistencia.consecutivo,    
            spdd_pa_inconsistencia.descripcion,
            spdd_pa_inconsistencia.ID_LS_ESTADO_INC idLsEstadoInc,
            CASE
                WHEN ID_LS_ESTADO_INC = (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''PA_INCONSISTENCIA_CERRADA'')
                    THEN ''Cerrada''
                WHEN ID_LS_ESTADO_INC =  (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''PA_INCONSISTENCIA_SOLICITUD'')
                    THEN ''En solicitud de cierre''
                WHEN    
                    ID_LS_ESTADO_INC = (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''PA_INCONSISTENCIA_ACTIVA'')
                    THEN ''Activa''
            END stringLsEstadoInc,
            '''' AS JUSTIFICACION,
            spdd_pa_inconsistencia.vigencia,
            spdd_pa_inconsistencia.momento,
            ('' '') as modulosconcatenados,
            ('' '') AS tiposconcatenados,
            SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD as codigoEntidad,
            0 as codigoProyectoInversion,
            0 as nombreProyectoInversion,
            SPDD_REPORTE_ENTIDAD.nombre as nombreEntidadLocalidad,
            SPDD_PDD.ID_PLAN_DESARROLLO AS IdPlanDesarrollo,
            SPDD_PDD.nombre_plan AS NombrePlanDesarrollo,
            0 AS ID_PROY_INVERSION
        FROM
            spdd_pa_inconsistencia
            INNER JOIN SPDD_BP_PROYECTO_INVERSION
            ON SPDD_BP_PROYECTO_INVERSION.ID_PROY_INVERSION = spdd_pa_inconsistencia.ID_PROY_INVERSION
            INNER JOIN SPDD_PDD
            ON SPDD_PDD.ID_PLAN_DESARROLLO = SPDD_BP_PROYECTO_INVERSION.ID_PLAN_DESARROLLO
            INNER JOIN SPDD_REPORTE_ENTIDAD
            ON SPDD_REPORTE_ENTIDAD.CODIGO_DISTRITAL = SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD
            INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE
            ON SPDD_ARGUMENTO_LISTA_SIMPLE.ID_ARGUMENTO = spdd_pa_inconsistencia.ID_LS_ESTADO_INC
        WHERE  
            spdd_pa_inconsistencia.MOMENTO ' || V_MOMENTO ||
            ' AND SPDD_PDD.ID_PLAN_DESARROLLO = '||P_ID_PLAN_DESARROLLO||' AND spdd_pa_inconsistencia.vigencia = '||P_VIGENCIA||' AND SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD = '||P_CODIGO_ENTIDAD||V_MODULO||V_TIPO
            ||V_QUERY_INDICADOR_1
            ||V_QUERY_INDICADOR_2
            ||' ORDER  BY 2,8,1';    
ELSE
    V_QUERY:='SELECT
        spdd_pa_inconsistencia.id_inconsistencia,
        spdd_pa_inconsistencia.modulo,
        spdd_pa_inconsistencia.submodulo,
        spdd_pa_inconsistencia.tipo,
        CASE spdd_pa_inconsistencia.tipo
        WHEN 0 
            THEN (''	Inconsistencia'')
        ELSE (''Alerta'')
        END stringTipo,
        spdd_pa_inconsistencia.bloqueante bloqueante,
        CASE spdd_pa_inconsistencia.bloqueante
            WHEN 1 THEN (''Si'')
        ELSE (''No'')
        END stringbloqueante,
        spdd_pa_inconsistencia.consecutivo,    
        spdd_pa_inconsistencia.descripcion,
        spdd_pa_inconsistencia.ID_LS_ESTADO_INC idLsEstadoInc,
        CASE
            WHEN ID_LS_ESTADO_INC = (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''PA_INCONSISTENCIA_CERRADA'')
                THEN ''Cerrada''
            WHEN ID_LS_ESTADO_INC =  (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''PA_INCONSISTENCIA_SOLICITUD'')
                THEN ''En solicitud de cierre''
            WHEN    
                ID_LS_ESTADO_INC = (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = ''PA_INCONSISTENCIA_ACTIVA'')
                THEN ''Activa''
        END stringLsEstadoInc,
        '''' AS JUSTIFICACION,
        spdd_pa_inconsistencia.vigencia,
        spdd_pa_inconsistencia.momento,
        ('' '') as modulosconcatenados,
        ('' '') AS tiposconcatenados,
        SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD as codigoEntidad,
        SPDD_BP_PROYECTO_INVERSION.codigo as codigoProyectoInversion,
        SPDD_BP_PROYECTO_INVERSION.nombre as nombreProyectoInversion,
        SPDD_REPORTE_ENTIDAD.nombre as nombreEntidadLocalidad,
        SPDD_PDD.ID_PLAN_DESARROLLO AS IdPlanDesarrollo,
        SPDD_PDD.nombre_plan AS NombrePlanDesarrollo,
        SPDD_BP_PROYECTO_INVERSION.ID_PROY_INVERSION
    FROM
        spdd_pa_inconsistencia
        INNER JOIN SPDD_BP_PROYECTO_INVERSION
        ON SPDD_BP_PROYECTO_INVERSION.ID_PROY_INVERSION = spdd_pa_inconsistencia.ID_PROY_INVERSION
        INNER JOIN SPDD_PDD
        ON SPDD_PDD.ID_PLAN_DESARROLLO = SPDD_BP_PROYECTO_INVERSION.ID_PLAN_DESARROLLO
        INNER JOIN SPDD_REPORTE_ENTIDAD
        ON SPDD_REPORTE_ENTIDAD.CODIGO_DISTRITAL = SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD
        INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE
        ON SPDD_ARGUMENTO_LISTA_SIMPLE.ID_ARGUMENTO = spdd_pa_inconsistencia.ID_LS_ESTADO_INC
    WHERE  
        spdd_pa_inconsistencia.MOMENTO ' || V_MOMENTO ||
        ' AND SPDD_PDD.ID_PLAN_DESARROLLO = '||P_ID_PLAN_DESARROLLO||' AND spdd_pa_inconsistencia.vigencia = '||P_VIGENCIA||' AND SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD = '||P_CODIGO_ENTIDAD
        ||' AND (SPDD_BP_PROYECTO_INVERSION.ID_PROY_INVERSION = '||P_ID_PROY_INVERSION||' OR '||P_ID_PROY_INVERSION||' = 0)' ||V_MODULO||V_TIPO||' ORDER  BY spdd_pa_inconsistencia.id_inconsistencia';
END IF;

DBMS_OUTPUT.put_line ('Cadena 1:' ||V_QUERY);

EXECUTE IMMEDIATE V_QUERY;    
open datos_salida for
V_QUERY;


END;
  GRANT EXECUTE ON "SPDD"."SP_CONSULTA_INCONSISTENCIA_T" TO "SPDD_ADMIN"
