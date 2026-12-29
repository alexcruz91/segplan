CREATE OR REPLACE FUNCTION SPDD."FN_REPORTE_UBICACION_SEGCU1381"
RETURN INT
AS
/*
@Author Jose Estevez
@Version 1.1 05/10/2021 Se inserta inconsistencua del CUS 138-1 con las nuevas tablas de Seguimiento
@Version se ajusta estructura del query
@Version 1.3 23/11/2021 para entidades no alcaldias
@Version 1.4 Se descartan registros que ya tengan estado Cerrado o Solicitud de cierre
*/
V_RETORNO INT:=1;
BEGIN
INSERT INTO SPDD_PA_SEG_INCONSISTENCIA (
    SELECT DISTINCT 0,
                    'Indicadores',
                    'Indicadores',
                    1,
                    0,
                    1,
                    'Indicadores a los cuales no se les reporto ejecución',
                    (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'PA_INCONSISTENCIA_ACTIVA'),
                    '',
                    SPDD_PA_INDICADOR_SEG.VIGENCIA,--FLUJO.VIGENCIA,
                    null,
                    SPDD_PDD.ID_PLAN_DESARROLLO,
                    SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD

    FROM SPDD_PA_INDICADOR_SEG
             INNER JOIN SPDD_PDD_MP_INDICADOR_ENTIDAD
                        ON SPDD_PA_INDICADOR_SEG.ID_MP_IND_ENTIDAD = SPDD_PDD_MP_INDICADOR_ENTIDAD.ID_MP_IND_ENTIDAD
             INNER JOIN SPDD_PA_INDICADOR_ANUALIZA_SEG
 	                    ON SPDD_PA_INDICADOR_SEG.ID_PA_INDICADOR = SPDD_PA_INDICADOR_ANUALIZA_SEG.ID_PA_INDICADOR
             INNER JOIN SPDD_ENTIDAD
                        ON SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD = SPDD_ENTIDAD.CODIGO_ENTIDAD
             INNER JOIN SPDD_PDD_MP_INDICADOR
                        ON SPDD_PDD_MP_INDICADOR_ENTIDAD.ID_META_PROD_IND = SPDD_PDD_MP_INDICADOR.ID_META_PROD_IND
             INNER JOIN SPDD_PDD_INDICADOR
 	         ON SPDD_PDD_MP_INDICADOR.ID_INDICADOR = SPDD_PDD_INDICADOR.ID_INDICADOR
             INNER JOIN SPDD_PDD_META_PRODUCTO
                        ON SPDD_PDD_MP_INDICADOR.ID_META_PRODUCTO = SPDD_PDD_META_PRODUCTO.ID_META_PRODUCTO
             INNER JOIN SPDD_PDD_META_RESULTADO
                        ON SPDD_PDD_META_PRODUCTO.ID_META_RESULTADO = SPDD_PDD_META_RESULTADO.ID_META_RESULTADO
             INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO
                        ON SPDD_PDD_META_RESULTADO.ID_PROY_ESTRATEGICO = SPDD_PDD_NIVEL_ATRIBUTO.ID_ATRIBUTO
             INNER JOIN SPDD_PDD_NIVEL
                        ON SPDD_PDD_NIVEL_ATRIBUTO.ID_PDD_NIVEL = SPDD_PDD_NIVEL.ID_PDD_NIVEL
             INNER JOIN SPDD_PDD
                        ON SPDD_PDD_NIVEL.ID_PLAN_DESARROLLO = SPDD_PDD.ID_PLAN_DESARROLLO
    WHERE SPDD_PA_INDICADOR_SEG.ID_PA_INDICADOR NOT IN (SELECT DISTINCT spis.ID_PA_INDICADOR
                                                        FROM SPDD_PA_IND_SEGUIMIENTO spis
                                                        WHERE spis.MAGNITUD IS NOT NULL
                                                          AND spis.VIGENCIA = SPDD_PA_INDICADOR_SEG.VIGENCIA)
 	AND SPDD_PA_INDICADOR_SEG.ID_LS_ESTADO_PA  = (SELECT W.VALOR FROM SPDD_REGLA_NEGOCIO_LS W WHERE W.LLAVE = 'INDICADOR_ESTADO_PA_VIG')
    AND SPDD_ENTIDAD.ID_LS_CLASIFICACION <> (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE='CLASIFICACION_AL')
    AND SPDD_PA_INDICADOR_ANUALIZA_SEG.VIGENCIA = SPDD_PA_INDICADOR_SEG.VIGENCIA
    AND SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD NOT IN (
        SELECT
                CODIGO_ENTIDAD
            FROM
                SPDD_PA_SEG_INCONSISTENCIA
            WHERE
                CONSECUTIVO =  1 AND MODULO = 'Indicadores' AND VIGENCIA = SPDD_PA_INDICADOR_SEG.VIGENCIA
                AND DESCRIPCION = 'Indicadores a los cuales no se les reporto ejecucion'
                AND ID_LS_ESTADO IN (
                        SELECT
                            VALOR
                        FROM
                            SPDD_REGLA_NEGOCIO_LS
                        WHERE
                            LLAVE = 'PA_INCONSISTENCIA_CERRADA' OR LLAVE = 'PA_INCONSISTENCIA_SOLICITUD')
            )

);
    RETURN V_RETORNO;
 EXCEPTION
 WHEN OTHERS THEN
    V_RETORNO := 0;
    RETURN V_RETORNO;
END FN_REPORTE_UBICACION_SEGCU1381;
/