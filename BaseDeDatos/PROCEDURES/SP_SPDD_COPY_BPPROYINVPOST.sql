--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVPOST
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVPOST" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvPosterior SYS_REFCURSOR;
    v_BpProyInvPosterior SPDD_BP_PROY_INV_POSTERIOR%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvPosterior
    */
    OPEN c_BpProyInvPosterior FOR SELECT * FROM SPDD_BP_PROY_INV_POSTERIOR WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvPosterior INTO v_BpProyInvPosterior;
    EXIT WHEN c_BpProyInvPosterior%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_POSTERIOR(
        ID_POSTERIOR,
        YEAR,
        VALOR,
        ID_PROY_INVERSION
        ) VALUES (
        NULL,
        v_BpProyInvPosterior.YEAR,
        v_BpProyInvPosterior.VALOR,
        p_idProyInversionNuevo
        );
    END LOOP;
    CLOSE c_BpProyInvPosterior;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVPOST" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVPOST" TO "SPDD_CONSULTA"
