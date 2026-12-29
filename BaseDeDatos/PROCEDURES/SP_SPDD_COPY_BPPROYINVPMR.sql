--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVPMR
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVPMR" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvpmr SYS_REFCURSOR;
    v_BpProyInvpmr SPDD_BP_PROY_INV_PMR%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvPmr
    */
    OPEN c_BpProyInvpmr FOR SELECT * FROM SPDD_BP_PROY_INV_PMR WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvpmr INTO v_BpProyInvpmr;
    EXIT WHEN c_BpProyInvpmr%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_PMR(
        ID_PROY_PMR,
        ID_IND_MR,
        ID_PROY_INVERSION,
        ID_PROY_PMR_PADRE
        ) VALUES (
        NULL,
        v_BpProyInvpmr.ID_IND_MR,
        p_idProyInversionNuevo,
        v_BpProyInvpmr.ID_PROY_PMR
        );
    END LOOP;
    CLOSE c_BpProyInvpmr;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVPMR" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVPMR" TO "SPDD_CONSULTA"
