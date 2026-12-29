--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVOBRAPOT
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVOBRAPOT" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvobrapot SYS_REFCURSOR;
    v_BpProyInvobrapot SPDD_BP_PROY_INV_OBRA_POT%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvInciativa
    */
    OPEN c_BpProyInvobrapot FOR SELECT * FROM SPDD_BP_PROY_INV_OBRA_POT WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvobrapot INTO v_BpProyInvobrapot;
    EXIT WHEN c_BpProyInvobrapot%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_OBRA_POT(
        ID_PI_OBRA_POT,
        ID_PROY_INVERSION,
        ID_OBRA_PROY_POT,
        ID_PI_OBRA_POT_PADRE
        ) VALUES (
        NULL,
        p_idProyInversionNuevo,
        v_BpProyInvobrapot.ID_OBRA_PROY_POT,
        v_BpProyInvobrapot.ID_PI_OBRA_POT
        );
    END LOOP;
    CLOSE c_BpProyInvobrapot;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVOBRAPOT" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVOBRAPOT" TO "SPDD_CONSULTA"
