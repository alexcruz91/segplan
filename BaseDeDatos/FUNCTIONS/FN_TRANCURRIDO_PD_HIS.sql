--------------------------------------------------------
--  DDL for Function FN_TRANCURRIDO_PD_HIS
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE FUNCTION "SPDD"."FN_TRANCURRIDO_PD_HIS" (P_IDPLANDESA NUMBER, P_VIGENCIA NUMBER,
    P_CODENTIDAD VARCHAR2 := NULL, P_CODSECTOR VARCHAR2 := NULL) RETURN NUMBER
AS
    ------------------------------------------------------------------------------------------
    -- VERSION   AUTOR    FECHA       MOTIVO
	------------------------------------------------------------------------------------------
	-- 1.0.0.0   RCOSTA   28/09/2021  0. Función que calcula el porcentaje transcurrido del Plan
	--                                   de desarrollo (PDD).
	------------------------------------------------------------------------------------------
    vRESULTADO NUMBER;
BEGIN
    IF P_CODENTIDAD IS NULL AND P_CODSECTOR IS NULL THEN
        SELECT TRUNC(SUM(MAGNITUD_EJECUTADO)/SUM(MAGNITUD_PROGRAMADO)*100, 2)
        INTO vRESULTADO
        FROM VW_INFORMACION_AVANCE_PDD_HIS
        WHERE ID_PLAN_DESARROLLO = P_IDPLANDESA
            AND VIGENCIA <= P_VIGENCIA;
    ELSIF P_CODENTIDAD IS NOT NULL AND P_CODSECTOR IS NULL THEN
        SELECT
               CASE WHEN SUM(MAGNITUD_PROGRAMADO) = 0 THEN 0
                    ELSE TRUNC(SUM(MAGNITUD_EJECUTADO)/SUM(MAGNITUD_PROGRAMADO)*100, 2)
               END
        INTO vRESULTADO
        FROM VW_INDICADOR_FISICO_ENTIDAD_HIS
        WHERE ID_PLAN_DESARROLLO = P_IDPLANDESA
            AND VIGENCIA <= P_VIGENCIA
            AND CODIGO_DISTRITAL = P_CODENTIDAD;
    ELSIF P_CODENTIDAD IS NULL AND P_CODSECTOR IS NOT NULL THEN
        --VW_INDICADOR_FINANCIERO_SECTOR
        SELECT
               CASE WHEN SUM(RECURSO_PROGRAMADO) = 0 THEN 0
                    ELSE TRUNC(SUM(RECURSO_EJECUTADO)/SUM(RECURSO_PROGRAMADO)*100, 2)
               END
        INTO vRESULTADO
        FROM VW_INDICADOR_FINANCIERO_SECTOR_HIS
        WHERE ID_PLAN_DESARROLLO = P_IDPLANDESA
            AND VIGENCIA <= P_VIGENCIA
            AND CODIGO_SECTOR = P_CODSECTOR;
    END IF;

    RETURN vRESULTADO;

EXCEPTION
    WHEN ZERO_DIVIDE THEN
        RETURN 0;
END;
  GRANT EXECUTE ON "SPDD"."FN_TRANCURRIDO_PD_HIS" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."FN_TRANCURRIDO_PD_HIS" TO "SPDD_CONSULTA"
