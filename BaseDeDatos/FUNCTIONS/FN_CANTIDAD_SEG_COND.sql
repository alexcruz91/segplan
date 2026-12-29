--------------------------------------------------------
--  DDL for Function FN_CANTIDAD_SEG_COND
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE FUNCTION "SPDD"."FN_CANTIDAD_SEG_COND" (P_ID_PA_UBICACION NUMBER, P_ID_ETNICO NUMBER,
    P_VERSION_UBI NUMBER, P_VIGENCIA NUMBER) RETURN NUMBER
AS
    ------------------------------------------------------------------------------------------
    -- VERSION   AUTOR    FECHA       MOTIVO
	------------------------------------------------------------------------------------------
	-- 1.0.0.0   FSABOGAL 25/09/2023  Calcula la poblacion atendida del grupo/situacion/condicion
	--								  para los reportes de PA .
	------------------------------------------------------------------------------------------
	V_RESULTADO NUMBER;
BEGIN
SELECT factubseg.CANTIDAD INTO V_RESULTADO FROM SPDD_PA_ACT_UBI_SEG_COND_HIS factubseg
    INNER JOIN SPDD_PA_ACT_UBI_SEG_POB_HIS factubsegpob ON factubseg.ID_SEG_POB = factubsegpob.ID_SEG_POB and factubseg.VERSION_SEG_POB = factubsegpob.VERSION
    INNER JOIN SPDD_PA_ACT_UBI_ETARIO_HIS factethis on factubsegpob.ID_UBI_ETARIO = factethis.ID_UBI_ETARIO and factubsegpob.VERSION_UBI_ETARIO = factethis.VERSION
    INNER JOIN SPDD_PA_AFS_PLAN_APERTURA paper ON factethis.VERSION = paper.ID_APERTURA
    INNER JOIN SPDD_PA_AFS_PLANIFICACION SPAP ON paper.ID_PLANIFICACION = SPAP.ID_PLANIFICACION
    INNER JOIN SPDD_PA_ACT_UBI_ETARI_GRPO_HIS factubetgrseg ON factubseg.ID_ET_GRUPO = factubetgrseg.ID_ET_GRUPO and factubetgrseg.VERSION_UBI_ETARIO = factethis.VERSION
    WHERE factethis.ID_PA_UBICACION = P_ID_PA_UBICACION
        AND factubetgrseg.ID_ETNICO = P_ID_ETNICO AND factubseg.VERSION = (SELECT MAX(W.VERSION) FROM SPDD_PA_ACT_UBI_SEG_COND_HIS W WHERE W.ID_SEG_COND = factubseg.ID_SEG_COND AND W.VERSION_SEG_POB = factubseg.VERSION)
        AND factethis.VERSION =  P_VERSION_UBI
        AND SPAP.VIGENCIA = P_VIGENCIA
        AND factubseg.ID_SEG_POB = (SELECT MAX(factubseg.ID_SEG_POB) FROM SPDD_PA_ACT_UBI_SEG_COND_HIS factubseg
    INNER JOIN SPDD_PA_ACT_UBI_SEG_POB_HIS factubsegpob ON factubseg.ID_SEG_POB = factubsegpob.ID_SEG_POB and factubseg.VERSION_SEG_POB = factubsegpob.VERSION
    INNER JOIN SPDD_PA_ACT_UBI_ETARIO_HIS factethis on factubsegpob.ID_UBI_ETARIO = factethis.ID_UBI_ETARIO and factubsegpob.VERSION_UBI_ETARIO = factethis.VERSION
    INNER JOIN SPDD_PA_AFS_PLAN_APERTURA paper ON factethis.VERSION = paper.ID_APERTURA
    INNER JOIN SPDD_PA_AFS_PLANIFICACION SPAP ON paper.ID_PLANIFICACION = SPAP.ID_PLANIFICACION
    INNER JOIN SPDD_PA_ACT_UBI_ETARI_GRPO_HIS factubetgrseg ON factubseg.ID_ET_GRUPO = factubetgrseg.ID_ET_GRUPO and factubetgrseg.VERSION_UBI_ETARIO = factethis.VERSION
    WHERE factethis.ID_PA_UBICACION = P_ID_PA_UBICACION
        AND factubetgrseg.ID_ETNICO = P_ID_ETNICO AND factubseg.VERSION = (SELECT MAX(W.VERSION) FROM SPDD_PA_ACT_UBI_SEG_COND_HIS W WHERE W.ID_SEG_COND = factubseg.ID_SEG_COND AND W.VERSION_SEG_POB = factubseg.VERSION)
        AND factethis.VERSION = P_VERSION_UBI
        AND SPAP.VIGENCIA = P_VIGENCIA)
	ORDER BY factubseg.VERSION desc
	FETCH FIRST 1 ROWS ONLY;
RETURN V_RESULTADO;
END;
  GRANT EXECUTE ON "SPDD"."FN_CANTIDAD_SEG_COND" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."FN_CANTIDAD_SEG_COND" TO "SPDD_CONSULTA"
