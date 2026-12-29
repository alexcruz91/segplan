--------------------------------------------------------
--  DDL for Procedure SP_REFRESH_MATERIALIZED_VIEWS
--------------------------------------------------------
set define off;

  CREATE OR REPLACE EDITIONABLE PROCEDURE "SPDD"."SP_REFRESH_MATERIALIZED_VIEWS" IS
BEGIN
    -- Refresca la vista materializada MV_PDL_NIVELES
    DBMS_MVIEW.REFRESH('MV_PDL_NIVELES', METHOD => 'C');

    -- Refresca la vista materializada MV_PDD_NIVELES
    DBMS_MVIEW.REFRESH('MV_PDD_NIVELES', METHOD => 'C');
END;
  GRANT EXECUTE ON "SPDD"."SP_REFRESH_MATERIALIZED_VIEWS" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_REFRESH_MATERIALIZED_VIEWS" TO "SPDD_CONSULTA"
