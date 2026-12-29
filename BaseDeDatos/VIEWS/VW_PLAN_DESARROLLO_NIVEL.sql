--------------------------------------------------------
--  DDL for View VW_PLAN_DESARROLLO_NIVEL
--------------------------------------------------------

  CREATE OR REPLACE FORCE NONEDITIONABLE VIEW "SPDD"."VW_PLAN_DESARROLLO_NIVEL" ("ID_PDD_NIVEL", "ID_NIVEL", "DESC_NIVEL", "ID_PLAN_DESARROLLO", "NOMBRE_PLAN", "VIGENCIA") AS SELECT
    --------------------------------------------------------------------------------
    -- VERSIÓN  AUTOR    FECHA     MOTIVO
    --------------------------------------------------------------------------------
    -- 1.0.0.0   SM    23/09/2021  Vista que es insumo de la tabla V_PLAN_DESARROLLO_NIVEL
    --                             Utilizada en el Visor Ciudadano
    --
    NIVEL.ID_PDD_NIVEL,
    NIVEL.COD_NIVEL AS ID_NIVEL,
    NIVEL.DESCRIPCION AS DESC_NIVEL,
    PDD.ID_PLAN_DESARROLLO,
    UPPER(PDD.NOMBRE_PLAN) AS NOMBRE_PLAN,
    CASE REGLA.LLAVE
        WHEN 'PDD_ESTADO_VIGENTE' THEN
            1
        ELSE
            0
    END AS VIGENCIA
FROM SPDD_PDD PDD
INNER JOIN SPDD_PDD_NIVEL NIVEL ON NIVEL.ID_PLAN_DESARROLLO = PDD.ID_PLAN_DESARROLLO
INNER JOIN SPDD_REGLA_NEGOCIO_LS REGLA ON REGLA.VALOR = PDD.ID_LS_ESTADO_PLAN
ORDER BY PDD.ID_PLAN_DESARROLLO, NIVEL.ID_PDD_NIVEL
  GRANT SELECT ON "SPDD"."VW_PLAN_DESARROLLO_NIVEL" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."VW_PLAN_DESARROLLO_NIVEL" TO "SPDD_CONSULTA"
