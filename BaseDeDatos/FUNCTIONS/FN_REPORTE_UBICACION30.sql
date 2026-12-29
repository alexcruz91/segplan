--------------------------------------------------------
--  DDL for Function FN_REPORTE_UBICACION30
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE FUNCTION "SPDD"."FN_REPORTE_UBICACION30" 
(
P_ID_PLAN_DESARROLLO SPDD_PDD.ID_PLAN_DESARROLLO%type,
P_VIGENCIA spdd_pa_inconsistencia.vigencia%type,
P_CODIGO_ENTIDAD SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD%TYPE,
P_ID_PROY_INVERSION spdd_pa_inconsistencia.id_proy_inversion%TYPE,
P_MOMENTO spdd_pa_inconsistencia.momento%TYPE 
)

RETURN INT
AS
/*
Módulo: Inconsistencias
Creado por: Andrés Morales - SoftManagement S.A
Fecha Creación: 28/09/2021
Fecha Actualización:
Función: Consulta y registra  las inconsistencias reporte 30
Nombre: -'Indicadores Asociados desde Instrumentos de Planeacion que no han sido programados por la entidad
*/
V_RETORNO INT:=1;
BEGIN
  INSERT INTO spdd_pa_inconsistencia (
SELECT DISTINCT
        0,                                  
        'Indicadores',
        'Anualización',                                  
        0,
        0,
        1,
        --'Indicadores Asociados desde Instrumentos de Planeacion que no han sido programados por la entidad',
        'Indicadores Asociados desde Instrumentos de Planeación que no han sido programados por la entidad',
        (SELECT VALOR FROM SPDD.SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA'),
        '',
        SPDD_PA_INDICADOR.VIGENCIA,
        null,
        P_MOMENTO,
        SPDD_PDD.ID_PLAN_DESARROLLO,
        SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD
FROM 
        SPDD_PDD_INDICADOR
        INNER JOIN SPDD_PDD_MP_INDICADOR
        ON SPDD_PDD_MP_INDICADOR.ID_INDICADOR = SPDD_PDD_INDICADOR.ID_INDICADOR
        INNER JOIN SPDD_PDD_MP_INDICADOR_ENTIDAD
        ON spdd_pdd_mp_indicador_entidad.id_meta_prod_ind = spdd_pdd_mp_indicador.id_meta_prod_ind
        INNER JOIN SPDD_PA_INDICADOR
        ON SPDD_PA_INDICADOR.ID_MP_IND_ENTIDAD = SPDD_PDD_MP_INDICADOR_ENTIDAD.ID_MP_IND_ENTIDAD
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
        INNER JOIN SPDD_ENTIDAD entidad ON SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD = entidad.CODIGO_ENTIDAD 
	WHERE 
        NOT EXISTS (SELECT 1 FROM SPDD_PA_INDICADOR_ANUALIZA AN WHERE AN.ID_PA_INDICADOR = SPDD_PA_INDICADOR.ID_PA_INDICADOR )
		AND SPDD_PDD.id_plan_desarrollo = P_ID_PLAN_DESARROLLO
		AND SPDD_PA_INDICADOR.VIGENCIA = P_VIGENCIA
		AND SPDD_PA_INDICADOR.ID_LS_ESTADO_PA  = (SELECT W.VALOR FROM SPDD_REGLA_NEGOCIO_LS W WHERE W.LLAVE = 'INDICADOR_ESTADO_PA_VIG')
		AND entidad.ID_LS_CLASIFICACION <> (SELECT R.VALOR FROM SPDD_REGLA_NEGOCIO_LS R WHERE R.LLAVE = 'CLASIFICACION_AL')
		AND SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD = P_CODIGO_ENTIDAD
		AND NOT EXISTS (SELECT 1 FROM spdd_pa_inconsistencia R WHERE R.CODIGO_ENTIDAD = P_CODIGO_ENTIDAD 
							AND R.VIGENCIA = P_VIGENCIA AND R.ID_PDD = P_ID_PLAN_DESARROLLO AND R.CONSECUTIVO = 1 AND R.MODULO = 'Indicadores')
		);
    RETURN V_RETORNO;

 EXCEPTION
 WHEN OTHERS THEN 
    V_RETORNO := 0;
    RETURN V_RETORNO;
END FN_REPORTE_UBICACION30;
  GRANT EXECUTE ON "SPDD"."FN_REPORTE_UBICACION30" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."FN_REPORTE_UBICACION30" TO "SPDD_CONSULTA"
