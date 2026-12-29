--------------------------------------------------------
--  DDL for Function FN_VALIDACION_CONSTANTE31_B_HIS
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE FUNCTION "SPDD"."FN_VALIDACION_CONSTANTE31_B_HIS" (
 P_VIGENCIA VARCHAR 
,P_ID_PD INT 
,P_ID_ENTIDAD INT 
,P_INDICADOR INT 
,P_VIGENCIA_INDIVIDUAL INT
,P_MAGNITUD DECIMAL
,P_PLAN_APERTURA_ANTERIOR NUMBER
) 
RETURN INT AS V_RESULTADO INT;     
    /*
    Módulo: Inconsistencias
    Creado por: Andrés Morales - SoftManagement S.A
    Fecha Creación: 28/09/2021
    Fecha Actualización:
    Función: Valida y retorna el resultado de una sub anualizacion constante del reporte 31
    Nombre: Anualización de indicadores no corresponde con el tipo de anualización
    */

BEGIN
--
   SELECT 
            COUNT(SPDD_PA_INDICADOR_ANUALIZA_HIS.ID_ANUALIZA_IND) INTO V_RESULTADO
        FROM 
                SPDD_PDD_INDICADOR
                INNER JOIN SPDD_PDD_MP_INDICADOR
                    ON SPDD_PDD_MP_INDICADOR.ID_INDICADOR = SPDD_PDD_INDICADOR.ID_INDICADOR
                INNER JOIN SPDD_PDD_MP_INDICADOR_ENTIDAD
                    ON spdd_pdd_mp_indicador_entidad.id_meta_prod_ind = spdd_pdd_mp_indicador.id_meta_prod_ind
                INNER JOIN SPDD_PA_INDICADOR_HIS
                    ON SPDD_PA_INDICADOR_HIS.ID_MP_IND_ENTIDAD = SPDD_PDD_MP_INDICADOR_ENTIDAD.ID_MP_IND_ENTIDAD
                INNER JOIN SPDD_REPORTE_ENTIDAD
                    ON SPDD_REPORTE_ENTIDAD.CODIGO_DISTRITAL = SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD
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
                INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE ANUALIZACION
                    ON ANUALIZACION.ID_ARGUMENTO = SPDD_PA_INDICADOR_HIS.ID_LS_TIPO_ANUALIZA
                INNER JOIN SPDD_PA_INDICADOR_ANUALIZA_HIS
                    ON SPDD_PA_INDICADOR_ANUALIZA_HIS.ID_PA_INDICADOR = SPDD_PA_INDICADOR_HIS.ID_PA_INDICADOR
                    AND SPDD_PA_INDICADOR_HIS.VERSION = SPDD_PA_INDICADOR_ANUALIZA_HIS.VERSION_INDICADOR
        WHERE 
            SPDD_PA_INDICADOR_HIS.VIGENCIA = P_VIGENCIA
            AND SPDD_PDD.ID_PLAN_DESARROLLO = P_ID_PD
            AND SPDD_PDD_MP_INDICADOR_ENTIDAD.CODIGO_ENTIDAD = P_ID_ENTIDAD
            AND SPDD_PA_INDICADOR_HIS.ID_PA_INDICADOR = P_INDICADOR
            AND SPDD_PA_INDICADOR_HIS.VERSION = P_PLAN_APERTURA_ANTERIOR
            AND SPDD_PA_INDICADOR_ANUALIZA_HIS.VIGENCIA = P_VIGENCIA_INDIVIDUAL
            AND SPDD_PA_INDICADOR_HIS.MAGNITUD >= P_MAGNITUD;

RETURN V_RESULTADO;

END;
  GRANT EXECUTE ON "SPDD"."FN_VALIDACION_CONSTANTE31_B_HIS" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."FN_VALIDACION_CONSTANTE31_B_HIS" TO "SPDD_CONSULTA"
